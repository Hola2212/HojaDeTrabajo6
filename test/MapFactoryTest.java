import factory.MapFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MapFactoryTest {

    public MapFactory pruebita = new MapFactory();

    @Test
    void prueba() {
        assertTrue(pruebita.Prueba());
    }
}