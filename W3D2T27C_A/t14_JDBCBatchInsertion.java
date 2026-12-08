import java.sql.*;
import java.util.Scanner;

class JDBCBatchInsertion {
    static final String URL = "jdbc:mysql://localhost:3306/company_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees to insert (minimum 10): ");
        int n = sc.nextInt();
        sc.nextLine();

        if (n < 10) {
            System.out.println("Minimum 10 employees required. Setting count to 10.");
            n = 10;
        }

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO employees (emp_name, department, salary) VALUES (?, ?, ?)"
        );

        for (int i = 1; i <= n; i++) {
            System.out.println("Enter details for Employee " + i + ":");
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Department: ");
            String dept = sc.nextLine();
            System.out.print("Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();

            ps.setString(1, name);
            ps.setString(2, dept);
            ps.setDouble(3, salary);
            ps.addBatch();
        }

        try {
            int[] results = ps.executeBatch();
            int count = 0;
            for (int r : results) {
                if (r >= 0 || r == Statement.SUCCESS_NO_INFO) {
                    count++;
                }
            }
            System.out.println("Successfully processed records: " + count);
        } catch (BatchUpdateException e) {
            System.out.println("Batch execution failed: " + e.getMessage());
            int[] updateCounts = e.getUpdateCounts();
            int count = 0;
            for (int r : updateCounts) {
                if (r >= 0 || r == Statement.SUCCESS_NO_INFO) {
                    count++;
                }
            }
            System.out.println("Records processed before error: " + count);
        }

        ps.close();
        con.close();
        sc.close();
    }
}
