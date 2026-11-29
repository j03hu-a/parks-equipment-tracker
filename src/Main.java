import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Path DEFAULT_CSV_PATH = Paths.get("data", "inventory.csv");

    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager(DEFAULT_CSV_PATH);
        manager.loadFromFile();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1":
                        printEquipmentTable("Equipment Status Dashboard", manager.getItems());
                        break;
                    case "2":
                        System.out.print("Enter new equipment ID (e.g., EQ03): ");
                        String newId = scanner.nextLine();
                        System.out.print("Enter equipment name: ");
                        String newName = scanner.nextLine();
                        System.out.println(manager.addEquipment(newId, newName));
                        break;
                    case "3":
                        System.out.print("Enter equipment ID to check out / return: ");
                        String toggleId = scanner.nextLine();
                        System.out.println(manager.toggleEquipmentStatus(toggleId));
                        break;
                    case "4":
                        handleFilterMenu(scanner, manager);
                        break;
                    case "5":
                        manager.saveToFile();
                        System.out.println("Inventory saved to " + DEFAULT_CSV_PATH + ". Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please enter a number from 1 to 5.");
                        break;
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("=== Parks Equipment Tracker ===");
        System.out.println("1. View equipment status dashboard");
        System.out.println("2. Add new equipment");
        System.out.println("3. Check out / return equipment");
        System.out.println("4. Search or filter equipment");
        System.out.println("5. Save and exit");
        System.out.print("Choose an option: ");
    }

    private static void handleFilterMenu(Scanner scanner, InventoryManager manager) {
        System.out.println("Filter by: (A)vailable, (C)hecked Out, or (K)eyword search?");
        System.out.print("Choose A, C, or K: ");
        String mode = scanner.nextLine().trim().toUpperCase();

        switch (mode) {
            case "A":
                printEquipmentTable("Available Equipment", manager.filterByAvailability(true));
                break;
            case "C":
                printEquipmentTable("Checked-Out Equipment", manager.filterByAvailability(false));
                break;
            case "K":
                System.out.print("Enter keyword: ");
                String keyword = scanner.nextLine();
                printEquipmentTable("Search Results for '" + keyword.trim() + "'", manager.searchByName(keyword));
                break;
            default:
                System.out.println("Filter cancelled. Returning to main menu.");
                break;
        }
    }

    private static void printEquipmentTable(String title, List<Equipment> items) {
        System.out.println();
        System.out.println("--- " + title + " ---");
        if (items.isEmpty()) {
            System.out.println("No equipment items to display.");
            return;
        }
        System.out.printf("%-8s | %-24s | %-12s%n", "ID", "Item Name", "Status");
        System.out.println("---------+--------------------------+-------------");
        for (Equipment item : items) {
            System.out.printf("%-8s | %-24s | %-12s%n",
                    item.getId(),
                    truncate(item.getName(), 24),
                    item.getStatusLabel());
        }
    }

    private static String truncate(String text, int maxLen) {
        if (text.length() <= maxLen) {
            return text;
        }
        return text.substring(0, maxLen - 3) + "...";
    }
}
