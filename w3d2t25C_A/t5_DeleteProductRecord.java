import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class t5_DeleteProductRecord {
    private static final String URL = "jdbc:mysql://localhost:3306/inventory_db";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static void main(String[] args) {
        String deleteSQL = "DELETE FROM products WHERE product_id = ?";
        String selectAllSQL = "SELECT product_id, product_name, category, price, quantity FROM products";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement deleteStmt = conn.prepareStatement(deleteSQL);
             Statement selectStmt = conn.createStatement();
             Scanner scanner = new Scanner(System.in)) {

            System.out.print("Enter Product ID to delete: ");
            int productId = scanner.nextInt();

            deleteStmt.setInt(1, productId);
            int rowsAffected = deleteStmt.executeUpdate();

            System.out.println("Affected rows: " + rowsAffected);
            if (rowsAffected > 0) {
                System.out.println("Product with ID " + productId + " deleted successfully.");
            } else {
                System.out.println("Product with ID " + productId + " does not exist.");
            }

            System.out.println("\n--- Remaining Products ---");
            try (ResultSet rs = selectStmt.executeQuery(selectAllSQL)) {
                System.out.printf("%-10s %-20s %-15s %-10s %-10s%n",
                        "ID", "Product Name", "Category", "Price", "Quantity");
                System.out.println("---------------------------------------------------------------------");

                boolean hasProducts = false;
                while (rs.next()) {
                    hasProducts = true;
                    System.out.printf("%-10d %-20s %-15s %-10.2f %-10d%n",
                            rs.getInt("product_id"),
                            rs.getString("product_name"),
                            rs.getString("category"),
                            rs.getDouble("price"),
                            rs.getInt("quantity"));
                }

                if (!hasProducts) {
                    System.out.println("No products remaining in inventory.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
