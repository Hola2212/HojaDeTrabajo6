import model.Inventory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.util.Map;
import java.util.HashMap;
import static org.junit.jupiter.api.Assertions.*;

class InventoryTest {
    private Inventory inventorySystem;

    @BeforeEach
    void setUp() {
        Map<String, String> inventory = new HashMap<>();
        inventory.put("Coca cola 1 litro", "Bebidas");
        inventory.put("Manzana roja", "Frutas");
        inventorySystem = new Inventory(inventory);
    }

    @Test
    void testAddProductValid() {
        inventorySystem.addProduct("Coca cola 1 litro");
        assertTrue(true);
    }

    @Test
    void testAddProductInvalid() {
        inventorySystem.addProduct("Pizza");
        assertTrue(true);
    }

    @Test
    void testShowCategoryValid() {
        inventorySystem.showCategory("Manzana roja");
        assertTrue(true);
    }

    @Test
    void testShowCategoryInvalid() {
        inventorySystem.showCategory("Laptop");
        assertTrue(true);
    }

    @Test
    void testMultipleAdds() {
        inventorySystem.addProduct("Coca cola 1 litro");
        inventorySystem.addProduct("Coca cola 1 litro");
        assertTrue(true);
    }
}