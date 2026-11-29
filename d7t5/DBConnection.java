
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    static String url = "jdbc:mysql://localhost:3306/d7db1";
    static String username = "root";
    static String password = System.getenv("DB_PASSWORD");

    public static Connection getConnection() {

        if (password == null || password.isEmpty()) {
            throw new IllegalStateException("Set the DB_PASSWORD environment variable.");
        }

        try {
            Connection connection = DriverManager.getConnection(url, username, password);

            System.out.println("Connected to the database!");
            return connection;

        } catch (SQLException e) {

            System.out.println("Failed to connect to the database.");
            e.printStackTrace();
            return null;
        }
    }
}
