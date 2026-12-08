import java.sql.*;
import java.util.Scanner;

class OnlineCourseEnrollment {
    static final String URL = "jdbc:mysql://localhost:3306/course_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Insert Enrollment");
            System.out.println("2. Display All Enrollments");
            System.out.println("3. Search Enrollment by Email");
            System.out.println("4. Update Amount Paid");
            System.out.println("5. Delete Enrollment");
            System.out.println("6. Display Students with Pending Fees");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Enter student name: ");
                String name = sc.nextLine();
                System.out.print("Enter email: ");
                String email = sc.nextLine();
                System.out.print("Enter course name: ");
                String course = sc.nextLine();
                System.out.print("Enter course fee: ");
                double fee = sc.nextDouble();
                System.out.print("Enter amount paid: ");
                double paid = sc.nextDouble();
                sc.nextLine();
                String status = (paid >= fee) ? "Paid" : "Pending";

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO enrollments (student_name, email, course_name, course_fee, amount_paid, status) VALUES (?, ?, ?, ?, ?, ?)"
                );
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, course);
                ps.setDouble(4, fee);
                ps.setDouble(5, paid);
                ps.setString(6, status);
                ps.executeUpdate();
                System.out.println("Enrollment inserted successfully.");
            } else if (ch == 2) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM enrollments");
                while (rs.next()) {
                    System.out.println(rs.getInt("enrollment_id") + " | " + rs.getString("student_name") + " | " +
                        rs.getString("email") + " | " + rs.getString("course_name") + " | " +
                        rs.getDouble("course_fee") + " | " + rs.getDouble("amount_paid") + " | " + rs.getString("status"));
                }
            } else if (ch == 3) {
                System.out.print("Enter email: ");
                String email = sc.nextLine();
                PreparedStatement ps = con.prepareStatement("SELECT * FROM enrollments WHERE email = ?");
                ps.setString(1, email);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    System.out.println(rs.getInt("enrollment_id") + " | " + rs.getString("student_name") + " | " +
                        rs.getString("email") + " | " + rs.getString("course_name") + " | " +
                        rs.getDouble("course_fee") + " | " + rs.getDouble("amount_paid") + " | " + rs.getString("status"));
                }
            } else if (ch == 4) {
                System.out.print("Enter enrollment ID: ");
                int id = sc.nextInt();
                System.out.print("Enter new amount paid: ");
                double paid = sc.nextDouble();

                PreparedStatement checkPs = con.prepareStatement("SELECT course_fee FROM enrollments WHERE enrollment_id = ?");
                checkPs.setInt(1, id);
                ResultSet rs = checkPs.executeQuery();
                if (rs.next()) {
                    double fee = rs.getDouble("course_fee");
                    String status = (paid >= fee) ? "Paid" : "Pending";
                    PreparedStatement ps = con.prepareStatement(
                        "UPDATE enrollments SET amount_paid = ?, status = ? WHERE enrollment_id = ?"
                    );
                    ps.setDouble(1, paid);
                    ps.setString(2, status);
                    ps.setInt(3, id);
                    ps.executeUpdate();
                    System.out.println("Amount paid updated successfully.");
                } else {
                    System.out.println("Enrollment not found.");
                }
            } else if (ch == 5) {
                System.out.print("Enter enrollment ID: ");
                int id = sc.nextInt();
                PreparedStatement ps = con.prepareStatement("DELETE FROM enrollments WHERE enrollment_id = ?");
                ps.setInt(1, id);
                int rows = ps.executeUpdate();
                System.out.println(rows > 0 ? "Enrollment deleted successfully." : "Enrollment not found.");
            } else if (ch == 6) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM enrollments WHERE amount_paid < course_fee");
                while (rs.next()) {
                    double pending = rs.getDouble("course_fee") - rs.getDouble("amount_paid");
                    System.out.println(rs.getInt("enrollment_id") + " | " + rs.getString("student_name") + " | " +
                        rs.getString("email") + " | " + rs.getString("course_name") + " | Pending: " + pending);
                }
            } else if (ch == 7) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        con.close();
        sc.close();
    }
}
