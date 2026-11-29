import java.nio.file.Path;
import java.nio.file.Paths;

public class InventoryManagerTest {
    public static void main(String[] args) {
        Path testFile = Paths.get("test", "sample-inventory.csv");
        InventoryManager manager = new InventoryManager(testFile);

        manager.addEquipment("EQ01", "Basketball");
        manager.addEquipment("EQ02", "Volleyball Net");
        manager.toggleEquipmentStatus("EQ01");

        if (!manager.findById("EQ01").isCheckedOut()) {
            throw new AssertionError("Expected EQ01 to be checked out");
        }
        System.out.println("MVP check passed.");
    }
}
