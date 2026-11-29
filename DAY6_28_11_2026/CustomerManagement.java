import java.sql.*;
import java.util.Scanner;

class CustomerManagement {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/d6t1";
        String user = "root";
        String password = System.getenv("DB_PASSWORD");
        if (password == null || password.isEmpty()) {
            System.err.println("Set the DB_PASSWORD environment variable before running this program.");
            return;
        }

        try (
            Connection con = DriverManager.getConnection(url, user, password);
            Scanner sc = new Scanner(System.in)
        ) {
            System.out.println("Connected to shopping database successfully.");

            while (true) {
                System.out.println("1. Register New Customer");
                System.out.println("2. Display All Customers");
                System.out.println("3. Search Customer by ID");
                System.out.println("4. Search Customer by Phone Number");
                System.out.println("5. Display Customers by City");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        String insertQuery = "INSERT INTO customers VALUES (?, ?, ?, ?, ?)";
                        try (PreparedStatement pstmt = con.prepareStatement(insertQuery)) {
                            System.out.print("Enter Customer ID: ");
                            int id = Integer.parseInt(sc.nextLine());

                            System.out.print("Enter Customer Name: ");
                            String name = sc.nextLine();

                            System.out.print("Enter Email: ");
                            String email = sc.nextLine();

                            System.out.print("Enter Phone Number: ");
                            String phone = sc.nextLine();

                            System.out.print("Enter City: ");
                            String city = sc.nextLine();

                            pstmt.setInt(1, id);
                            pstmt.setString(2, name);
                            pstmt.setString(3, email);
                            pstmt.setString(4, phone);
                            pstmt.setString(5, city);

                            int rows = pstmt.executeUpdate();
                            System.out.println(rows + " customer registered successfully.");
                        }
                        break;

                    case 2:
                        String selectAllQuery = "SELECT * FROM customers";
                        try (
                            Statement stmt = con.createStatement();
                            ResultSet rs = stmt.executeQuery(selectAllQuery)
                        ) {
                            boolean found = false;
                            while (rs.next()) {
                                found = true;
                                System.out.println(
                                    "ID: " + rs.getInt("customer_id") +
                                    " | Name: " + rs.getString("customer_name") +
                                    " | Email: " + rs.getString("email") +
                                    " | Phone: " + rs.getString("phone") +
                                    " | City: " + rs.getString("city")
                                );
                            }
                            if (!found) {
                                System.out.println("No customers found.");
                            }
                        }
                        break;

                    case 3:
                        String searchByIdQuery = "SELECT * FROM customers WHERE customer_id = ?";
                        try (PreparedStatement pstmt = con.prepareStatement(searchByIdQuery)) {
                            System.out.print("Enter Customer ID to search: ");