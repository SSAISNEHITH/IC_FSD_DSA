import java.sql.*;
import java.util.Scanner;

class StudentPerformanceAnalysis {
    static final String URL = "jdbc:mysql://localhost:3306/college_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Total Number of Students");
            System.out.println("2. Average Marks");
            System.out.println("3. Highest and Lowest Marks");
            System.out.println("4. Students Who Scored Above Average");
            System.out.println("5. Department-wise Student Count");
            System.out.println("6. Department-wise Average Marks");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            Statement st = con.createStatement();

            if (ch == 1) {
                ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM students");
                if (rs.next()) {
                    System.out.println("Total Students: " + rs.getInt(1));
                }
            } else if (ch == 2) {
                ResultSet rs = st.executeQuery("SELECT AVG(marks) FROM students");
                if (rs.next()) {
                    System.out.println("Average Marks: " + rs.getDouble(1));
                }
            } else if (ch == 3) {
                ResultSet rs = st.executeQuery("SELECT MAX(marks), MIN(marks) FROM students");
                if (rs.next()) {
                    System.out.println("Highest Marks: " + rs.getDouble(1));
                    System.out.println("Lowest Marks: " + rs.getDouble(2));
                }
            } else if (ch == 4) {
                ResultSet rs = st.executeQuery("SELECT * FROM students WHERE marks > (SELECT AVG(marks) FROM students)");
                while (rs.next()) {
                    System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " +
                        rs.getString(3) + " | " + rs.getDouble(4));
                }
            } else if (ch == 5) {
                ResultSet rs = st.executeQuery("SELECT department, COUNT(*) FROM students GROUP BY department");
                while (rs.next()) {
                    System.out.println(rs.getString(1) + " : " + rs.getInt(2));
                }
            } else if (ch == 6) {
                ResultSet rs = st.executeQuery("SELECT department, AVG(marks) FROM students GROUP BY department");
                while (rs.next()) {
                    System.out.println(rs.getString(1) + " : " + rs.getDouble(2));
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
