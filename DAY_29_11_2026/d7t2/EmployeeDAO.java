
import java.sql.*;

public class EmployeeDAO {

    String url = "jdbc:mysql://localhost:3306/d7db1";
    String username = "root";
    String password = "YOUR_PASSWORD";

    public Connection getConnection() throws SQLException {

        return DriverManager.getConnection(url, username, password);
    }

    public void insertEmployee(Employee emp) {

        String query = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, emp.getEmployeeId());
            ps.setString(2, emp.getEmployeeName());
            ps.setString(3, emp.getDesignation());
            ps.setDouble(4, emp.getSalary());
            ps.setString(5, emp.getDepartment());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee Inserted Successfully!");
            }

        }
        catch (SQLException e) {
            System.out.println("Insert Error: " + e.getMessage());
        }
    }

    public Employee getEmployeeById(int employeeId) {

        String query = "SELECT * FROM employees WHERE employeeId = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, employeeId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Employee emp = new Employee(
                    rs.getInt("employeeId"),
                    rs.getString("employeeName"),
                    rs.getString("designation"),
                    rs.getDouble("salary"),
                    rs.getString("department")
                );

                return emp;
            }

        }
        catch (SQLException e) {
            System.out.println("Search Error: " + e.getMessage());
        }

        return null;
    }

    public void updateSalary(int employeeId, double newSalary) {

        String query = "UPDATE employees SET salary = ? WHERE employeeId = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, newSalary);
            ps.setInt(2, employeeId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Salary Updated Successfully!");
            }
            else {
                System.out.println("Employee Not Found!");
            }

        }
        catch (SQLException e) {
            System.out.println("Update Error: " + e.getMessage());
        }
    }

    public void updateSalary(int employeeId, double percentage,
                             boolean isPercentage) {

        if (!isPercentage) {
            System.out.println("Invalid Update Type!");
            return;
        }

        if (percentage < 0) {
            System.out.println("Percentage cannot be negative!");
            return;
        }

        String query = "UPDATE employees SET salary = salary + " +
                       "(salary * ? / 100) WHERE employeeId = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, percentage);
            ps.setInt(2, employeeId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Salary Incremented Successfully!");
            }
            else {
                System.out.println("Employee Not Found!");
            }

        }
        catch (SQLException e) {
            System.out.println("Update Error: " + e.getMessage());
        }
    }
}
