import org.junit.jupiter.api.Test;
import java.util.*;

class InventoryPerformanceTest {

    @Test
    void testHashMapPerformance() throws InterruptedException {
        Map<String, String> map = new HashMap<>();
        for (int i = 0; i < 100000; i++) {
            map.put("Producto" + i, "Categoria");
        }
        Thread.sleep(2000); // da tiempo a VisualVM
        long start = System.nanoTime();
        for (int j = 0; j < 200; j++) {
            for (int i = 0; i < 100000; i++) {
                map.get("Producto50000");
            }
        }
        long end = System.nanoTime();
        System.out.println("Tiempo: " + (end - start));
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