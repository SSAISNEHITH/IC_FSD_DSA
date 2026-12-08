import java.sql.*;
import java.util.*;

class Book {
    int bookId;
    String bookName;
    String author;
    double price;
    int availableCopies;

    Book(int bookId, String bookName, String author, double price, int availableCopies) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
        this.availableCopies = availableCopies;
    }
}

class LibraryCollectionsJDBC {
    static final String URL = "jdbc:mysql://localhost:3306/library_db";
    static final String USER = "root";
    static final String PASS = "root";

    static void syncCollections(Connection con, ArrayList<Book> bookList, HashSet<String> authors, HashMap<Integer, Book> bookMap) throws Exception {
        bookList.clear();
        authors.clear();
        bookMap.clear();

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM books");
        while (rs.next()) {
            Book b = new Book(
                rs.getInt("book_id"),
                rs.getString("book_name"),
                rs.getString("author"),
                rs.getDouble("price"),
                rs.getInt("available_copies")
            );
            bookList.add(b);
            authors.add(b.author);
            bookMap.put(b.bookId, b);
        }
    }

    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        Scanner sc = new Scanner(System.in);

        ArrayList<Book> bookList = new ArrayList<>();
        HashSet<String> authors = new HashSet<>();
        HashMap<Integer, Book> bookMap = new HashMap<>();

        syncCollections(con, bookList, authors, bookMap);

        while (true) {
            System.out.println("\n1. Display All Books (ArrayList)");
            System.out.println("2. Display Unique Authors (HashSet)");
            System.out.println("3. Search Book by ID (HashMap)");
            System.out.println("4. Insert New Book");
            System.out.println("5. Update Book Availability");
            System.out.println("6. Remove Book Record");
            System.out.println("7. Display Books Filtered by Author");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                for (Book b : bookList) {
                    System.out.println(b.bookId + " | " + b.bookName + " | " + b.author + " | " + b.price + " | Copies: " + b.availableCopies);
                }
            } else if (ch == 2) {
                for (String a : authors) {
                    System.out.println(a);
                }
            } else if (ch == 3) {
                System.out.print("Enter book ID: ");
                int id = sc.nextInt();
                Book b = bookMap.get(id);
                if (b != null) {
                    System.out.println(b.bookId + " | " + b.bookName + " | " + b.author + " | " + b.price + " | Copies: " + b.availableCopies);
                } else {
                    System.out.println("Book not found.");
                }
            } else if (ch == 4) {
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

                syncCollections(con, bookList, authors, bookMap);
                System.out.println("Book inserted and collections synchronized.");
            } else if (ch == 5) {
                System.out.print("Enter book ID: ");
                int id = sc.nextInt();
                System.out.print("Enter updated available copies: ");
                int copies = sc.nextInt();

                PreparedStatement ps = con.prepareStatement("UPDATE books SET available_copies = ? WHERE book_id = ?");
                ps.setInt(1, copies);
                ps.setInt(2, id);
                int rows = ps.executeUpdate();
                if (rows > 0) {
                    syncCollections(con, bookList, authors, bookMap);
                    System.out.println("Availability updated and collections synchronized.");
                } else {
                    System.out.println("Book not found.");
                }
            } else if (ch == 6) {
                System.out.print("Enter book ID: ");
                int id = sc.nextInt();
                PreparedStatement ps = con.prepareStatement("DELETE FROM books WHERE book_id = ?");
                ps.setInt(1, id);
                int rows = ps.executeUpdate();
                if (rows > 0) {
                    syncCollections(con, bookList, authors, bookMap);
                    System.out.println("Book removed and collections synchronized.");
                } else {
                    System.out.println("Book not found.");
                }
            } else if (ch == 7) {
                System.out.print("Enter author name: ");
                String author = sc.nextLine();
                for (Book b : bookList) {
                    if (b.author.equalsIgnoreCase(author)) {
                        System.out.println(b.bookId + " | " + b.bookName + " | " + b.author + " | " + b.price + " | Copies: " + b.availableCopies);
                    }
                }
            } else if (ch == 8) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        con.close();
        sc.close();
    }
}
