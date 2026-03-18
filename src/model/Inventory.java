package model;
import java.io.PrintStream;
import java.util.*;
/*
* Code written in english, but as information is in spanish, User interaction is in spanish
* */

public class Inventory implements IInventory {
    private Map<String, String> inventory;
    private Map<String, Integer> cart;
    private PrintStream imp = new PrintStream(System.out);

    public Inventory(Map<String, String> inventory) {
        this.inventory = inventory;
        this.cart = new HashMap<>();
    }

    @Override
    public void addProduct(String product) {
        if (!inventory.containsKey(product)) {
            imp.println("Producto no existe en el inventario");
            return;
        }
        cart.put(product, cart.getOrDefault(product, 0) + 1);
        imp.println("Producto agregado");
    }

    @Override
    public void showCategory(String product) {
        if (!inventory.containsKey(product)) {
            imp.println("Producto no encontrado");
            return;
        }
        imp.println("Categoria: " + inventory.get(product));
    }

    @Override
    public void showCart() {
        for (String product : cart.keySet()) {
            imp.println(product + " | " + inventory.get(product) + " | Cantidad: " + cart.get(product));
        }
    }

    @Override
    public void showSortedCart() {
        Map<String, String> sorted = new TreeMap<>();
        for (String product : cart.keySet()) {
            sorted.put(product, inventory.get(product));
        }
        for (String product : sorted.keySet()) {
            imp.println(product + " | " + sorted.get(product) + " | Cantidad: " + cart.get(product));
        }
    }

    @Override
    public void showInventory() {
        for (String product : inventory.keySet()) {
            imp.println(product + " | " + inventory.get(product));
        }
    }

    @Override
    public void showSortedInventory() {
        Map<String, String> sorted = new TreeMap<>(inventory);
        for (String product : sorted.keySet()) {
            imp.println(product + " | " + sorted.get(product));
        }
    }
}
