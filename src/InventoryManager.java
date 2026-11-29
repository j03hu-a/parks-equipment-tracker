import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class InventoryManager {
    private final List<Equipment> items = new ArrayList<>();
    private final Path storagePath;

    public InventoryManager(Path storagePath) {
        this.storagePath = storagePath;
    }

    public List<Equipment> getItems() {
        return new ArrayList<>(items);
    }

    public void loadFromFile() {
        items.clear();
        if (!Files.exists(storagePath)) {
            return;
        }

        try (BufferedReader reader = Files.newBufferedReader(storagePath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.equalsIgnoreCase("id,name,status")) {
                    continue;
                }
                Equipment parsed = Equipment.fromCsvLine(trimmed);
                if (parsed != null && findById(parsed.getId()) == null) {
                    items.add(parsed);
                }
            }
        } catch (IOException e) {
            System.out.println("Warning: Could not read " + storagePath + " (" + e.getMessage() + ")");
        }
    }

    public boolean saveToFile() {
        try {
            Path parent = storagePath.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            // Overwrite on save rather than appending so status changes stay accurate.
            try (BufferedWriter writer = Files.newBufferedWriter(storagePath, StandardCharsets.UTF_8)) {
                writer.write("id,name,status");
                writer.newLine();
                for (Equipment item : items) {
                    writer.write(item.toCsvLine());
                    writer.newLine();
                }
            }
            return true;
        } catch (IOException e) {
            System.out.println("Error: Could not save to " + storagePath + " (" + e.getMessage() + ")");
            return false;
        }
    }

    public String addEquipment(String rawId, String rawName) {
        String id = rawId == null ? "" : rawId.trim().toUpperCase(Locale.ROOT);
        String name = rawName == null ? "" : rawName.trim();

        if (id.isEmpty() || name.isEmpty()) {
            return "Both an equipment ID and a name are required.";
        }
        if (findById(id) != null) {
            return "An item with ID '" + id + "' already exists.";
        }

        items.add(new Equipment(id, name, false));
        return "Added " + id + " (" + name + ") as Available.";
    }

    public String toggleEquipmentStatus(String rawId) {
        String id = rawId == null ? "" : rawId.trim().toUpperCase(Locale.ROOT);
        Equipment target = findById(id);
        if (target == null) {
            return "No equipment found with ID '" + id + "'.";
        }
        String newStatus = target.toggleCheckOut();
        return "Updated " + target.getId() + " (" + target.getName() + ") -> " + newStatus + ".";
    }

    public List<Equipment> searchByName(String keyword) {
        String query = keyword == null ? "" : keyword.trim().toLowerCase(Locale.ROOT);
        List<Equipment> matches = new ArrayList<>();
        for (Equipment item : items) {
            if (query.isEmpty() || item.getName().toLowerCase(Locale.ROOT).contains(query)) {
                matches.add(item);
            }
        }
        return matches;
    }

    public List<Equipment> filterByAvailability(boolean onlyAvailable) {
        List<Equipment> matches = new ArrayList<>();
        for (Equipment item : items) {
            // Checked-out items have isCheckedOut() == true; available items have isCheckedOut() == false.
            if (item.isCheckedOut() != onlyAvailable) {
                matches.add(item);
            }
        }
        return matches;
    }

    public Equipment findById(String id) {
        for (Equipment item : items) {
            if (item.getId().equalsIgnoreCase(id)) {
                return item;
            }
        }
        return null;
    }
}
