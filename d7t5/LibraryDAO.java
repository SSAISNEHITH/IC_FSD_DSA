
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LibraryDAO {

    public void addBook(Book book) {
        String sql = "INSERT INTO books(bookName, author, availableCopies) VALUES(?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, book.getBookName());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getAvailableCopies());

            ps.executeUpdate();
            System.out.println("Book added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void displayBooks() {
        String sql = "SELECT * FROM books";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== BOOK DETAILS =====");

            while (rs.next()) {
                System.out.println("Book ID: " + rs.getInt("bookId"));
                System.out.println("Book Name: " + rs.getString("bookName"));
                System.out.println("Author: " + rs.getString("author"));
                System.out.println("Available Copies: " + rs.getInt("availableCopies"));
                System.out.println("-------------------------");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void registerMember(LibraryMember member) {
        String sql = "INSERT INTO members(memberName, memberType) VALUES(?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, member.getMemberName());
            ps.setString(2, member.getMemberType());

            ps.executeUpdate();

            System.out.println("Member registered successfully!");
            System.out.println("Member Type: " + member.getMemberType());
            System.out.println("Borrow Limit: " + member.calculateBorrowLimit());

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void searchBook(int bookId) {
        String sql = "SELECT * FROM books WHERE bookId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("\nBook ID: " + rs.getInt("bookId"));
                    System.out.println("Book Name: " + rs.getString("bookName"));
                    System.out.println("Author: " + rs.getString("author"));
                    System.out.println("Available Copies: " + rs.getInt("availableCopies"));
                } else {
                    System.out.println("Book not found!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void issueBook(int bookId) {
        String sql = "UPDATE books SET availableCopies = availableCopies - 1 WHERE bookId = ? AND availableCopies > 0";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book issued successfully!");
            } else {
                System.out.println("Book not found or no copies available!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void returnBook(int bookId) {
        String sql = "UPDATE books SET availableCopies = availableCopies + 1 WHERE bookId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book returned successfully!");
            } else {
                System.out.println("Book not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void displayAvailableBooks() {
        String sql = "SELECT * FROM books WHERE availableCopies > 0";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== AVAILABLE BOOKS =====");

            while (rs.next()) {
                System.out.println("Book ID: " + rs.getInt("bookId"));
                System.out.println("Book Name: " + rs.getString("bookName"));
                System.out.println("Author: " + rs.getString("author"));
                System.out.println("Available Copies: " + rs.getInt("availableCopies"));
                System.out.println("-------------------------");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}