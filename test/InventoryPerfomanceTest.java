import org.junit.jupiter.api.Test;
import java.util.*;

class InventoryPerformanceTest {

    @Test
    void testHashMapPerformance() {
        Map<String, String> map = new HashMap<>();

        // llenar mapa
        for (int i = 0; i < 100000; i++) {
            map.put("Producto" + i, "Categoria");
        }

        long start = System.nanoTime();

        for (int i = 0; i < 100000; i++) {
            map.get("Producto50000");
        }

        long end = System.nanoTime();

        System.out.println("HashMap tiempo: " + (end - start) + " ns");
    }

    @Test
    void compareMapsPerformance() {
        testMap(new HashMap<>());
        testMap(new TreeMap<>());
        testMap(new LinkedHashMap<>());
    }

    private void testMap(Map<String, String> map) {
        for (int i = 0; i < 100000; i++) {
            map.put("Producto" + i, "Categoria");
        }

        long start = System.nanoTime();

        for (int i = 0; i < 100000; i++) {
            map.get("Producto50000");
        }

        long end = System.nanoTime();

        System.out.println(map.getClass().getSimpleName() +
                ": " + (end - start) + " ns");
    }
}