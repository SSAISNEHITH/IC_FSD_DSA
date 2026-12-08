import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class t1_StudentInsert {
    private static final String URL = "jdbc:mysql://localhost:3306/student_db";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static void main(String[] args) {
        String insertSQL = "INSERT INTO students (student_name, email, department, marks) VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(insertSQL);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Connected to student_db successfully.");
            System.out.print("Enter number of students to insert (minimum 5): ");
            int count = scanner.nextInt();
            scanner.nextLine();

            if (count < 5) {
                System.out.println("Minimum 5 records required. Setting count to 5.");
                count = 5;
            }

            for (int i = 1; i <= count; i++) {
                System.out.println("\nEnter details for Student " + i + ":");
                System.out.print("Name: ");
                String name = scanner.nextLine();

                System.out.print("Email: ");
                String email = scanner.nextLine();

                System.out.print("Department: ");
                String department = scanner.nextLine();

                System.out.print("Marks: ");
                double marks = scanner.nextDouble();
                scanner.nextLine();

                pstmt.setString(1, name);
                pstmt.setString(2, email);
                pstmt.setString(3, department);
                pstmt.setDouble(4, marks);

                int rowsAffected = pstmt.executeUpdate();
                if (rowsAffected > 0) {
                    System.out.println("Student record inserted successfully!");
                } else {
                    System.out.println("Failed to insert student record.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
