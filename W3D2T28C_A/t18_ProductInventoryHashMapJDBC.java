import java.sql.*;
import java.util.*;

class Product {
    int productId;
    String productName;
    String category;
    double price;
    int quantity;

    Product(int productId, String productName, String category, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }
}

class ProductInventoryHashMapJDBC {
    static final String URL = "jdbc:mysql://localhost:3306/inventory_db";
    static final String USER = "root";
    static final String PASS = "root";

    static HashMap<Integer, Product> loadProducts(Connection con) throws Exception {
        HashMap<Integer, Product> map = new HashMap<>();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM products");
        while (rs.next()) {
            Product p = new Product(
                rs.getInt("product_id"),
                rs.getString("product_name"),
                rs.getString("category"),
                rs.getDouble("price"),
                rs.getInt("quantity")
            );
            map.put(p.productId, p);
        }
        return map;
    }

    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        Scanner sc = new Scanner(System.in);

        HashMap<Integer, Product> productMap = loadProducts(con);

        while (true) {
            System.out.println("\n1. Display All Products");
            System.out.println("2. Search Product by ID");
            System.out.println("3. Identify Low Stock Products (Quantity < 10)");
            System.out.println("4. Update Product Quantity & Sync HashMap");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            if (ch == 1) {
                for (Map.Entry<Integer, Product> entry : productMap.entrySet()) {
                    Product p = entry.getValue();
                    System.out.println(p.productId + " | " + p.productName + " | " + p.category + " | " + p.price + " | Qty: " + p.quantity);
                }
            } else if (ch == 2) {
                System.out.print("Enter product ID: ");
                int id = sc.nextInt();
                Product p = productMap.get(id);
                if (p != null) {
                    System.out.println(p.productId + " | " + p.productName + " | " + p.category + " | " + p.price + " | Qty: " + p.quantity);
                } else {
                    System.out.println("Product not found.");
                }
            } else if (ch == 3) {
                for (Product p : productMap.values()) {
                    if (p.quantity < 10) {
                        System.out.println(p.productId + " | " + p.productName + " | Qty: " + p.quantity);
                    }
                }
            } else if (ch == 4) {
                System.out.print("Enter product ID: ");
                int id = sc.nextInt();
                System.out.print("Enter new quantity: ");
                int qty = sc.nextInt();

                PreparedStatement ps = con.prepareStatement("UPDATE products SET quantity = ? WHERE product_id = ?");
                ps.setInt(1, qty);
                ps.setInt(2, id);
                int rows = ps.executeUpdate();
                if (rows > 0) {
                    productMap = loadProducts(con);
                    System.out.println("Quantity updated and HashMap synchronized.");
                } else {
                    System.out.println("Product not found.");
                }
            } else if (ch == 5) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        con.close();
        sc.close();
    }
}
