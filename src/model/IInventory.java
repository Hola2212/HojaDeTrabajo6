package model;

public interface IInventory {
    void addProduct(String product);
    void showCategory(String product);
    void showCart();
    void showOrderedCart();
    void showInventory();
    void showSortedInventory();
}
