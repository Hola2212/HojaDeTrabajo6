package controller;

import java.io.PrintStream;
import java.util.*;
import model.*;
import factory.*;
import util.*;

public class Controller {
    private PrintStream imp;
    private IInventory system;
    private Scanner sc;

    public void Initialize() {
        sc = new Scanner(System.in);
        imp = new PrintStream(System.out);
        imp.println("Seleccione tipo de Map:");
        imp.println("1. HashMap");
        imp.println("2. TreeMap");
        imp.println("3. LinkedHashMap");
        int opcion = EnterOnlyIntegers();
        Map<String, String> inventory = MapFactory.getMap(opcion); //If it is not a given option, it goes with the
                                                                    //default option (HashMap)
        FileLoader.loadFile(inventory, "data/ListadoProducto.txt");
        system = new Inventory(inventory);
        menu();
    }

    public int EnterOnlyIntegers() {
        while (!sc.hasNextInt()) {
            imp.println("Input is not an Integer.");
            sc.nextLine();
        }
        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }

    public void menu() {
        int option;
        do {
            imp.println("\nMENU");
            imp.println("1. Agregar producto");
            imp.println("2. Mostrar categoria");
            imp.println("3. Mostrar carrito");
            imp.println("4. Mostrar carrito ordenado");
            imp.println("5. Mostrar inventario");
            imp.println("6. Mostrar inventario ordenado");
            imp.println("0. Salir");
            option = EnterOnlyIntegers();
            switch (option) {
                case 1 -> {
                    imp.println("Ingrese el producto: ");
                    String product = sc.nextLine();
                    system.addProduct(product.trim());
                }
                case 2 -> {
                    imp.println("Ingrese el producto: ");
                    String product = sc.nextLine();
                    system.showCategory(product.trim());
                }
                case 3 -> {
                    system.showCart();
                }
                case 4 -> {
                    system.showSortedCart();
                }
                case 5 -> {
                    system.showInventory();
                }
                case 6 -> {
                    system.showSortedInventory();
                }
                case 0 -> imp.println("Closing...");
                default -> {
                    imp.println("Invalid option.");
                }
            }
        } while(option != 0);
    }
}