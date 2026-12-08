import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class t4_UpdateEmployeeSalary {
    private static final String URL = "jdbc:mysql://localhost:3306/company_db";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static void main(String[] args) {
        String updateSQL = "UPDATE employees SET salary = ? WHERE employee_id = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(updateSQL);
             Scanner scanner = new Scanner(System.in)) {

            System.out.print("Enter Employee ID: ");
            int employeeId = scanner.nextInt();

            System.out.print("Enter New Salary: ");
            double newSalary = scanner.nextDouble();

            pstmt.setDouble(1, newSalary);
            pstmt.setInt(2, employeeId);

            int rowsAffected = pstmt.executeUpdate();
            System.out.println("Affected rows: " + rowsAffected);

            if (rowsAffected > 0) {
                System.out.println("Employee salary updated successfully!");
            } else {
                System.out.println("Update failed: Employee ID " + employeeId + " not found.");
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
