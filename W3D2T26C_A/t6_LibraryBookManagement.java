import java.sql.*;
import java.util.Scanner;

class LibraryBookManagement {
    static final String URL = "jdbc:mysql://localhost:3306/library_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Insert Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Update Book Price and Available Copies");
            System.out.println("5. Delete Book");
            System.out.println("6. Display Available Books (Copies > 0)");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Enter book name: ");
                String name = sc.nextLine();
                System.out.print("Enter author: ");
                String author = sc.nextLine();
                System.out.print("Enter price: ");
                double price = sc.nextDouble();
                System.out.print("Enter available copies: ");
                int copies = sc.nextInt();

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO books (book_name, author, price, available_copies) VALUES (?, ?, ?, ?)"
                );
                ps.setString(1, name);
                ps.setString(2, author);
                ps.setDouble(3, price);
                ps.setInt(4, copies);
                ps.executeUpdate();
                System.out.println("Book inserted successfully.");
            } else if (ch == 2) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM books");
                while (rs.next()) {
                    System.out.println(rs.getInt("book_id") + " | " + rs.getString("book_name") + " | " +
                        rs.getString("author") + " | " + rs.getDouble("price") + " | " + rs.getInt("available_copies"));
                }
            } else if (ch == 3) {
                System.out.print("Enter book ID: ");
                int id = sc.nextInt();
                PreparedStatement ps = con.prepareStatement("SELECT * FROM books WHERE book_id = ?");
                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    System.out.println(rs.getInt("book_id") + " | " + rs.getString("book_name") + " | " +
                        rs.getString("author") + " | " + rs.getDouble("price") + " | " + rs.getInt("available_copies"));
                } else {
                    System.out.println("Book not found.");
                }
            } else if (ch == 4) {
                System.out.print("Enter book ID: ");
                int id = sc.nextInt();
                System.out.print("Enter new price: ");
                double price = sc.nextDouble();
                System.out.print("Enter new available copies: ");
                int copies = sc.nextInt();

                PreparedStatement ps = con.prepareStatement(
                    "UPDATE books SET price = ?, available_copies = ? WHERE book_id = ?"
                );
                ps.setDouble(1, price);
                ps.setInt(2, copies);
                ps.setInt(3, id);
                int rows = ps.executeUpdate();
                System.out.println(rows > 0 ? "Book updated successfully." : "Book not found.");
            } else if (ch == 5) {
                System.out.print("Enter book ID: ");
                int id = sc.nextInt();
                PreparedStatement ps = con.prepareStatement("DELETE FROM books WHERE book_id = ?");
                ps.setInt(1, id);
                int rows = ps.executeUpdate();
                System.out.println(rows > 0 ? "Book deleted successfully." : "Book not found.");
            } else if (ch == 6) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM books WHERE available_copies > 0");
                while (rs.next()) {
                    System.out.println(rs.getInt("book_id") + " | " + rs.getString("book_name") + " | " +
                        rs.getString("author") + " | " + rs.getDouble("price") + " | " + rs.getInt("available_copies"));
                }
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
