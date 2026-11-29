package DAY_29_11_2026;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    static String url = "jdbc:mysql://localhost:3306/d7db1";
    static String user = "root";

    public static Connection getConnection() {
        String password = System.getenv("DB_PASSWORD");
        if (password == null || password.isEmpty()) {
            System.out.println("Connection Failed: Set the DB_PASSWORD environment variable.");
            return null;
        }

        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            System.out.println("Connection Failed: " + e.getMessage());
            return null;
        }
    }
}
