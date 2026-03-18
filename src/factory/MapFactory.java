package factory;
import java.util.*;

public class MapFactory {
    public static Map<String, String> getMap(int option) {
        switch (option) {
            /* case 1 -> {
                return new HashMap<>();
            } */ //Unnecessary condition as it will fall through the default case
            case 2 -> {
                return new TreeMap<>();
            }
            case 3 -> {
                return new LinkedHashMap<>();
            }
            default -> {
                return new HashMap<>();
            }
        }
    }
}
