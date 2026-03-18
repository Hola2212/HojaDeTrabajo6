package util;
import java.io.*;
import java.util.*;

public class FileLoader {
    public static void loadFile(Map<String, String> inventory, String file) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                String category = parts[0].trim();
                String product = parts[1].trim();
                inventory.put(product, category);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error while reading the file: " + e.getMessage());
        }
    }
}