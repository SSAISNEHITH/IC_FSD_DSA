import java.sql.*;
import java.util.ArrayList;

public class StudentDAO {

    String url = "jdbc:mysql://localhost:3306/student";
    String username = "root";
    String password = "Admin@123";

    // Database Connection

    public Connection getConnection() throws SQLException {

        return DriverManager.getConnection(
            url, username, password
        );
    }

    // 1. Retrieve All Students

    public ArrayList<Student> getAllStudents() {

        ArrayList<Student> list = new ArrayList<>();

        String query = "SELECT * FROM students";

        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {

                Student s = new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("department"),
                    rs.getInt("age"),
                    rs.getDouble("marks")
                );

                list.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // 2. Insert Student

    public boolean insertStudent(Student s) {

        String query = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setString(3, s.getDepartment());
            ps.setInt(4, s.getAge());
            ps.setDouble(5, s.getMarks());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 3. Update Student Marks

    public boolean updateMarks(int id, double marks) {

        String query = "UPDATE students SET marks = ? " +
                       "WHERE student_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, marks);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 4. Delete Student

    public boolean deleteStudent(int id) {

        String query = "DELETE FROM students WHERE student_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}