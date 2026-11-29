public class Equipment {
    private final String id;
    private final String name;
    private boolean checkedOut;

    public Equipment(String id, String name, boolean checkedOut) {
        this.id = id;
        this.name = name;
        this.checkedOut = checkedOut;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean isCheckedOut() {
        return checkedOut;
    }

    public String toggleCheckOut() {
        checkedOut = !checkedOut;
        return getStatusLabel();
    }

    public String getStatusLabel() {
        return checkedOut ? "Checked Out" : "Available";
    }

    // Replace commas so item names do not split into extra CSV columns on save.
    public String toCsvLine() {
        String safeName = name.replace(",", "/");
        return id + "," + safeName + "," + (checkedOut ? "CHECKED_OUT" : "AVAILABLE");
    }

    public static Equipment fromCsvLine(String line) {
        String[] parts = line.split(",", -1);
        if (parts.length < 3) {
            return null;
        }
        String id = parts[0].trim();
        String name = parts[1].trim();
        String status = parts[2].trim().toUpperCase();

        if (id.isEmpty() || name.isEmpty()) {
            return null;
        }
        if (!status.equals("AVAILABLE") && !status.equals("CHECKED_OUT")) {
            return null;
        }
        return new Equipment(id, name, status.equals("CHECKED_OUT"));
    }
}
