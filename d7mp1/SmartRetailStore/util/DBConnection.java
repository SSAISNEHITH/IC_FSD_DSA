package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = System.getenv().getOrDefault(
            "SMART_RETAIL_DB_URL",
            "jdbc:mysql://localhost:3306/retail_store");
    private static final String USER = System.getenv("SMART_RETAIL_DB_USER");
    private static final String PASSWORD = System.getenv("SMART_RETAIL_DB_PASSWORD");

    public static Connection getConnection() {
        if (USER == null || USER.trim().isEmpty() || PASSWORD == null || PASSWORD.isEmpty()) {
            System.err.println(
                    "Database credentials are not configured. Set SMART_RETAIL_DB_USER and SMART_RETAIL_DB_PASSWORD.");
            return null;
        }

        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
            return null;
        }
    }
}
