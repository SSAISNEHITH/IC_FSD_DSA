import java.sql.*;
import java.util.Scanner;

class ProductInventoryAnalysis {
    static final String URL = "jdbc:mysql://localhost:3306/inventory_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Display Products with Quantity Below 10");
            System.out.println("2. Calculate Total Inventory Value");
            System.out.println("3. Display Products by Category");
            System.out.println("4. Find Most Expensive Product");
            System.out.println("5. Display Products Sorted by Price");
            System.out.println("6. Update Stock Quantity (Add New Stock)");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM products WHERE quantity < 10");
                while (rs.next()) {
                    System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " +
                        rs.getString(3) + " | " + rs.getDouble(4) + " | " + rs.getInt(5));
                }
            } else if (ch == 2) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT SUM(price * quantity) FROM products");
                if (rs.next()) {
                    System.out.println("Total Inventory Value: " + rs.getDouble(1));
                }
            } else if (ch == 3) {
                System.out.print("Enter category: ");
                String cat = sc.nextLine();
                PreparedStatement ps = con.prepareStatement("SELECT * FROM products WHERE category = ?");
                ps.setString(1, cat);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " +
                        rs.getString(3) + " | " + rs.getDouble(4) + " | " + rs.getInt(5));
                }
            } else if (ch == 4) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM products ORDER BY price DESC LIMIT 1");
                if (rs.next()) {
                    System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " +
                        rs.getString(3) + " | " + rs.getDouble(4) + " | " + rs.getInt(5));
                }
            } else if (ch == 5) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM products ORDER BY price ASC");
                while (rs.next()) {
                    System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " +
                        rs.getString(3) + " | " + rs.getDouble(4) + " | " + rs.getInt(5));
                }
            } else if (ch == 6) {
                System.out.print("Enter product ID: ");
                int id = sc.nextInt();
                System.out.print("Enter newly received stock quantity: ");
                int newStock = sc.nextInt();

                PreparedStatement ps = con.prepareStatement(
                    "UPDATE products SET quantity = quantity + ? WHERE product_id = ?"
                );
                ps.setInt(1, newStock);
                ps.setInt(2, id);
                int rows = ps.executeUpdate();
                System.out.println(rows > 0 ? "Stock quantity updated." : "Product not found.");
            } else if (ch == 7) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        con.close();
        sc.close();
    }
}
