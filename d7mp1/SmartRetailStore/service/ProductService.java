
package service;
import dao.ProductDAO;
import interfaces.ProductOperations;
import model.Product;
import java.util.Scanner;
public class ProductService implements ProductOperations {
    private Scanner sc;
    private ProductDAO productDAO;

    public ProductService(Scanner sc) {
        this.sc = sc;
        this.productDAO = new ProductDAO();
    }

    @Override
    public void addProduct() {
        System.out.print("Enter product name: ");
        String name = sc.nextLine();
        System.out.print("Enter category: ");
        String category = sc.nextLine();
        System.out.print("Enter price: ");
        double price = sc.nextDouble();
        System.out.print("Enter stock quantity: ");
        int stock = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter supplier: ");
        String supplier = sc.nextLine();
        Product product = new Product(0, name, category, price, stock, supplier);
        if (productDAO.addProduct(product)) {
            System.out.println("Product added successfully.");
        } else {
            System.out.println("Product could not be added.");
        }
    }

    @Override
    public void viewProducts() {
        productDAO.getAllProducts().forEach(System.out::println);
    }

    @Override
    public void searchProduct(int productId) {
        Product product = productDAO.searchProduct(productId);
        if (product != null) {
            System.out.println(product);
        } else {
            System.out.println("Product not found.");
        }
    }

    public void displayByCategory() {
        System.out.print("Enter category: ");
        String category = sc.nextLine();
        productDAO.searchByCategory(category).forEach(System.out::println);
    }

    @Override
    public void updateProduct(int productId) {
        System.out.print("Enter new price: ");
        double price = sc.nextDouble();
        System.out.print("Enter new stock quantity: ");
        int stock = sc.nextInt();
        sc.nextLine();

        boolean priceUpdated = productDAO.updatePrice(productId, price);
        boolean stockUpdated = productDAO.updateStock(productId, stock);
        if (priceUpdated && stockUpdated) {
            System.out.println("Product updated successfully.");
        } else {
            System.out.println("Product update failed.");
        }
    }

    @Override
    public void deleteProduct(int productId) {
        if (productDAO.deleteProduct(productId)) {
            System.out.println("Product deleted successfully.");
        } else {
            System.out.println("Product could not be deleted.");
        }
    }

    public void displayLowStock() {
        productDAO.getLowStockProducts().forEach(System.out::println);
    }

    public void displayCategories() {
        productDAO.getCategories().forEach(System.out::println);
    }

    public void displaySortedPrices() {
        productDAO.getPrices().forEach(System.out::println);
    }
}
