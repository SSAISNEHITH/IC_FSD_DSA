package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/training_institute_db?createDatabaseIfNotExist=true";
    private static final String USER = "root";       // Replace with your MySQL username
    private static final String PASSWORD = "password"; // Replace with your MySQL password

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void initializeDatabase() {
        String createStudents = """
            CREATE TABLE IF NOT EXISTS students (
                student_id INT PRIMARY KEY AUTO_INCREMENT,
                student_name VARCHAR(100) NOT NULL,
                email VARCHAR(100) UNIQUE NOT NULL,
                phone VARCHAR(15),
                department VARCHAR(50)
            )
            """;

        String createCourses = """
            CREATE TABLE IF NOT EXISTS courses (
                course_id INT PRIMARY KEY AUTO_INCREMENT,
                course_name VARCHAR(100) NOT NULL,
                course_fee DECIMAL(10,2) NOT NULL,
                duration INT NOT NULL
            )
            """;

        String createEnrollments = """
            CREATE TABLE IF NOT EXISTS enrollments (
                enrollment_id INT PRIMARY KEY AUTO_INCREMENT,
                student_id INT NOT NULL,
                course_id INT NOT NULL,
                amount_paid DECIMAL(10,2) NOT NULL,
                enrollment_status VARCHAR(30) NOT NULL,
                FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE RESTRICT,
                FOREIGN KEY (course_id) REFERENCES courses(course_id) ON DELETE RESTRICT
            )
            """;

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(createStudents);
            stmt.executeUpdate(createCourses);
            stmt.executeUpdate(createEnrollments);
        } catch (SQLException e) {
            System.err.println("Database Initialization Error: " + e.getMessage());
        }
    }
}
