import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class t2_DisplayEmployees {
    private static final String URL = "jdbc:mysql://localhost:3306/company_db";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static void main(String[] args) {
        String selectSQL = "SELECT employee_id, employee_name, designation, department, salary FROM employees";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(selectSQL)) {

            System.out.println("Connected to company_db successfully.\n");
            System.out.printf("%-8s %-20s %-18s %-15s %-12s%n",
                    "ID", "Name", "Designation", "Department", "Salary");
            System.out.println("---------------------------------------------------------------------------");

            boolean hasRecords = false;
            while (rs.next()) {
                hasRecords = true;
                int id = rs.getInt("employee_id");
                String name = rs.getString("employee_name");
                String designation = rs.getString("designation");
                String department = rs.getString("department");
                double salary = rs.getDouble("salary");

                System.out.printf("%-8d %-20s %-18s %-15s %-12.2f%n",
                        id, name, designation, department, salary);
            }

            if (!hasRecords) {
                System.out.println("No employee records found.");
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
