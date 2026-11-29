package DAY_29_11_2026;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class StudentDAO {

    public void insertStudent(Student s) {
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            System.out.println("Cannot insert: No database connection.");
            return;
        }

        String sql = "INSERT INTO students (studentId, studentName, age, department, email) VALUES (?, ?, ?, ?, ?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setInt(3, s.getAge());
            ps.setString(4, s.getDepartment());
            ps.setString(5, s.getEmail());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student saved to database.");
            }

            ps.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Insert error: " + e.getMessage());
        }
    }

    public ArrayList<Student> getAllStudents() {
        ArrayList<Student> list = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            System.out.println("Cannot fetch: No database connection.");
            return list;
        }

        String sql = "SELECT * FROM students";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("studentId");
                String name = rs.getString("studentName");
                int age = rs.getInt("age");
                String dept = rs.getString("department");
                String email = rs.getString("email");

                Student s = new Student(id, name, age, dept, email);
                list.add(s);
            }

            rs.close();
            ps.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Select error: " + e.getMessage());
        }

        return list;
    }
}