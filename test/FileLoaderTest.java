import util.FileLoader;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.util.Map;

class FileLoaderTest {

    @Test
    void testLoadFile() {
        Map<String, String> inventory = new HashMap<>();
        FileLoader.loadFile(inventory, "data/ListadoProducto.txt");
        assertFalse(inventory.isEmpty());
        assertTrue(inventory.containsKey("Coca cola 1 litro"));
    }
}