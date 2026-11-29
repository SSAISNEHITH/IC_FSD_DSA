import java.sql.*;
import java.util.*;
public class ResultDAO implements ResultOperations {
    public void insertResult(StudentResult student) {
        String sql = "INSERT INTO exam_results(studentId,studentName,subject,marks,result) VALUES(?,?,?,?,?)";
        try(Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, student.getStudentId());
            ps.setString(2, student.getStudentName());
            ps.setString(3, student.getSubject());
            ps.setInt(4, student.getMarks());
            ps.setString(5, student.getResult());
            ps.executeUpdate();
            System.out.println("Result inserted successfully");
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
    public List<StudentResult> retrieveResult(int studentId) {
        List<StudentResult> list = new ArrayList<>();
        String sql = "SELECT * FROM exam_results WHERE studentId=?";
        try(Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                StudentResult s = new StudentResult(rs.getInt("studentId"), rs.getString("studentName"), rs.getString("subject"), rs.getInt("marks"), rs.getString("result"));
                list.add(s);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    public void updateMarks(int studentId, String subject, int marks) {
        String sql = "UPDATE exam_results SET marks=? WHERE studentId=? AND subject=?";
        try(Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, marks);
            ps.setInt(2, studentId);
            ps.setString(3, subject);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Marks updated successfully" : "Student record not found");
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
    public void displayAbove80() {
        String sql = "SELECT * FROM exam_results WHERE marks > 80";
        try(Connection con = DBConnection.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while(rs.next()) {
                System.out.println("Student ID: " + rs.getInt("studentId"));
                System.out.println("Student Name: " + rs.getString("studentName"));
                System.out.println("Subject: " + rs.getString("subject"));
                System.out.println("Marks: " + rs.getInt("marks"));
                System.out.println("----------------------");
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
    public void calculateAverageMarks() {
        String sql = "SELECT AVG(marks) AS averageMarks FROM exam_results";
        try(Connection con = DBConnection.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            if(rs.next()) {
                System.out.println("Average Marks: " + rs.getDouble("averageMarks"));
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
}