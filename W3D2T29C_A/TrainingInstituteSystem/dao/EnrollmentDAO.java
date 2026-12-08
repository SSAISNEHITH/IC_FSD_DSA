package dao;

import model.Enrollment;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO {

    public boolean enrollStudentWithTransaction(Enrollment enrollment) throws SQLException {
        Connection conn = null;
        PreparedStatement checkCourseStmt = null;
        PreparedStatement insertEnrollStmt = null;

        String checkCourseSql = "SELECT course_fee FROM courses WHERE course_id = ?";
        String insertEnrollSql = "INSERT INTO enrollments (student_id, course_id, amount_paid, enrollment_status) VALUES (?, ?, ?, ?)";

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            checkCourseStmt = conn.prepareStatement(checkCourseSql);
            checkCourseStmt.setInt(1, enrollment.getCourseId());
            ResultSet rs = checkCourseStmt.executeQuery();

            if (!rs.next()) {
                throw new SQLException("Course ID " + enrollment.getCourseId() + " does not exist.");
            }
            double totalFee = rs.getDouble("course_fee");
            if (enrollment.getAmountPaid() > totalFee) {
                throw new SQLException("Amount paid (₹" + enrollment.getAmountPaid() + ") exceeds course fee (₹" + totalFee + ").");
            }

            String status = (enrollment.getAmountPaid() == totalFee) ? "PAID" : "PARTIAL";
            enrollment.setEnrollmentStatus(status);

            insertEnrollStmt = conn.prepareStatement(insertEnrollSql);
            insertEnrollStmt.setInt(1, enrollment.getStudentId());
            insertEnrollStmt.setInt(2, enrollment.getCourseId());
            insertEnrollStmt.setDouble(3, enrollment.getAmountPaid());
            insertEnrollStmt.setString(4, enrollment.getEnrollmentStatus());

            int rows = insertEnrollStmt.executeUpdate();
            conn.commit();
            return rows > 0;

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                    System.err.println("Transaction rolled back due to error: " + e.getMessage());
                } catch (SQLException ex) {
                    System.err.println("Rollback failed: " + ex.getMessage());
                }
            }
            throw e;
        } finally {
            if (checkCourseStmt != null) checkCourseStmt.close();
            if (insertEnrollStmt != null) insertEnrollStmt.close();
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }

    public List<String> getStudentEnrollmentsWithPendingFees() throws SQLException {
        List<String> report = new ArrayList<>();
        String sql = """
            SELECT e.enrollment_id, s.student_id, s.student_name, c.course_name,
                   c.course_fee, e.amount_paid, (c.course_fee - e.amount_paid) AS pending_fee,
                   e.enrollment_status
            FROM enrollments e
            JOIN students s ON e.student_id = s.student_id
            JOIN courses c ON e.course_id = c.course_id
            ORDER BY e.enrollment_id
            """;

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                String row = String.format(
                        "Enroll ID: %-3d | Student: %-16s (ID:%d) | Course: %-20s | Fee: ₹%-8.2f | Paid: ₹%-8.2f | Pending: ₹%-8.2f | Status: %s",
                        rs.getInt("enrollment_id"),
                        rs.getString("student_name"),
                        rs.getInt("student_id"),
                        rs.getString("course_name"),
                        rs.getDouble("course_fee"),
                        rs.getDouble("amount_paid"),
                        rs.getDouble("pending_fee"),
                        rs.getString("enrollment_status")
                );
                report.add(row);
            }
        }
        return report;
    }

    public List<String> getTotalAmountCollectedPerCourse() throws SQLException {
        List<String> summary = new ArrayList<>();
        String sql = """
            SELECT c.course_id, c.course_name, COUNT(e.enrollment_id) AS total_students,
                   COALESCE(SUM(e.amount_paid), 0) AS total_collected
            FROM courses c
            LEFT JOIN enrollments e ON c.course_id = e.course_id
            GROUP BY c.course_id, c.course_name
            ORDER BY c.course_id
            """;

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                String row = String.format(
                        "Course ID: %-3d | Course: %-22s | Enrolled Students: %-3d | Total Collected: ₹%.2f",
                        rs.getInt("course_id"),
                        rs.getString("course_name"),
                        rs.getInt("total_students"),
                        rs.getDouble("total_collected")
                );
                summary.add(row);
            }
        }
        return summary;
    }
}
