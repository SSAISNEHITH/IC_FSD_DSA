
package interfaces;
public interface InventoryOperations {
    void addStock(int productId,int quantity);
    void viewStock();
    void lowStockProducts();
    void viewStockHistory();
}
