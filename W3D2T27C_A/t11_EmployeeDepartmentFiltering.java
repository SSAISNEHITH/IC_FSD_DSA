import java.sql.*;
import java.util.Scanner;

class EmployeeDepartmentFiltering {
    static final String URL = "jdbc:mysql://localhost:3306/company_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Display Employees by Department");
            System.out.println("2. Display Employees Earning Above 40,000");
            System.out.println("3. Display Employees Earning Between 30,000 and 60,000");
            System.out.println("4. Display Employees Sorted by Salary");
            System.out.println("5. Display Top 5 Highest-Paid Employees");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Enter department name: ");
                String dept = sc.nextLine();
                PreparedStatement ps = con.prepareStatement("SELECT * FROM employees WHERE department = ?");
                ps.setString(1, dept);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " +
                        rs.getString(3) + " | " + rs.getDouble(4));
                }
            } else if (ch == 2) {
                PreparedStatement ps = con.prepareStatement("SELECT * FROM employees WHERE salary > ?");
                ps.setDouble(1, 40000);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " +
                        rs.getString(3) + " | " + rs.getDouble(4));
                }
            } else if (ch == 3) {
                PreparedStatement ps = con.prepareStatement("SELECT * FROM employees WHERE salary BETWEEN ? AND ?");
                ps.setDouble(1, 30000);
                ps.setDouble(2, 60000);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " +
                        rs.getString(3) + " | " + rs.getDouble(4));
                }
            } else if (ch == 4) {
                PreparedStatement ps = con.prepareStatement("SELECT * FROM employees ORDER BY salary ASC");
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " +
                        rs.getString(3) + " | " + rs.getDouble(4));
                }
            } else if (ch == 5) {
                PreparedStatement ps = con.prepareStatement("SELECT * FROM employees ORDER BY salary DESC LIMIT ?");
                ps.setInt(1, 5);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " +
                        rs.getString(3) + " | " + rs.getDouble(4));
                }
            } else if (ch == 6) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        con.close();
        sc.close();
    }
}
