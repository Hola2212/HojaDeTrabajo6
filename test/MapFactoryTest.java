import factory.MapFactory;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Map;

class MapFactoryTest {

    @Test
    void testHashMapCreation() {
        Map<String, String> map = MapFactory.getMap(1);
        assertEquals("HashMap", map.getClass().getSimpleName());
    }

    @Test
    void testTreeMapCreation() {
        Map<String, String> map = MapFactory.getMap(2);
        assertEquals("TreeMap", map.getClass().getSimpleName());
    }

    @Test
    void testLinkedHashMapCreation() {
        Map<String, String> map = MapFactory.getMap(3);
        assertEquals("LinkedHashMap", map.getClass().getSimpleName());
    }

    @Test
    void testDefaultCase() {
        Map<String, String> map = MapFactory.getMap(99);
        assertEquals("HashMap", map.getClass().getSimpleName());
    }
}