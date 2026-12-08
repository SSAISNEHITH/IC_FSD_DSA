package dao;

import model.Course;
import util.DBConnection;

import java.sql.*;
import java.util.HashMap;

public class CourseDAO {

    public boolean addCourse(Course course) throws SQLException {
        String sql = "INSERT INTO courses (course_name, course_fee, duration) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, course.getCourseName());
            pstmt.setDouble(2, course.getCourseFee());
            pstmt.setInt(3, course.getDuration());
            return pstmt.executeUpdate() > 0;
        }
    }

    public HashMap<Integer, Course> getAllCourses() throws SQLException {
        HashMap<Integer, Course> courseMap = new HashMap<>();
        String sql = "SELECT * FROM courses";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Course course = new Course(
                        rs.getInt("course_id"),
                        rs.getString("course_name"),
                        rs.getDouble("course_fee"),
                        rs.getInt("duration")
                );
                courseMap.put(course.getCourseId(), course);
            }
        }
        return courseMap;
    }

    public Course getCourseById(int courseId) throws SQLException {
        String sql = "SELECT * FROM courses WHERE course_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, courseId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Course(
                            rs.getInt("course_id"),
                            rs.getString("course_name"),
                            rs.getDouble("course_fee"),
                            rs.getInt("duration")
                    );
                }
            }
        }
        return null;
    }
}
