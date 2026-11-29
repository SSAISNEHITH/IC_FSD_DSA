import java.sql.*;

public class DBConnection {

    private static String url =
            "jdbc:mysql://localhost:3306/customerdb";
    private static String user = "root";
    private static String password = "Admin123";

    public static Connection getConnection() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(
                    url, user, password);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}