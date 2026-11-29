
public class ProductDAO implements ProductOperations {

    @Override
    public void addProduct(Product product) {
        System.out.println("Product added successfully!");
    }

    @Override
    public void viewProducts() {
        System.out.println("Displaying all products...");
    }

    @Override
    public void searchProduct(int productId) {
        System.out.println("Searching product ID: " + productId);
    }

    @Override
    public void updateProduct(int productId, Product product) {
        System.out.println("Product updated successfully!");
    }

    @Override
    public void deleteProduct(int productId) {
        System.out.println("Product deleted successfully!");
    }
}
