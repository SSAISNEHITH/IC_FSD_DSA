import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class t3_SearchStudentById {
    private static final String URL = "jdbc:mysql://localhost:3306/student_db";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static void main(String[] args) {
        String searchSQL = "SELECT student_id, student_name, email, department, marks FROM students WHERE student_id = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(searchSQL);
             Scanner scanner = new Scanner(System.in)) {

            System.out.print("Enter Student ID to search: ");
            int studentId = scanner.nextInt();

            pstmt.setInt(1, studentId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    System.out.println("\n--- Student Details ---");
                    System.out.println("Student ID : " + rs.getInt("student_id"));
                    System.out.println("Name       : " + rs.getString("student_name"));
                    System.out.println("Email      : " + rs.getString("email"));
                    System.out.println("Department : " + rs.getString("department"));
                    System.out.println("Marks      : " + rs.getDouble("marks"));
                } else {
                    System.out.println("No student found with ID: " + studentId);
                }
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
