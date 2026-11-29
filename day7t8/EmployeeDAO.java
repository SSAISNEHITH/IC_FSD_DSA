import java.sql.*;
import java.util.*;
public class EmployeeDAO {
    public void insertEmployee(Employee e) {
        String sql = "INSERT INTO employees(employee_name,salary,department_id,role) VALUES(?,?,?,?)";
        try(Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1,e.getEmployeeName());
            ps.setDouble(2,e.getSalary());
            ps.setInt(3,e.getDepartmentId());
            ps.setString(4,e.getRole());
            ps.executeUpdate();
            System.out.println("Employee inserted successfully");
        } catch(SQLException ex) {
            ex.printStackTrace();
        }
    }
    public void displayEmployeesDepartmentWise() {
        String sql = "SELECT d.department_name,e.employee_id,e.employee_name,e.salary,e.role FROM employees e JOIN departments d ON e.department_id=d.department_id ORDER BY d.department_id";
        try(Connection con = DBConnection.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while(rs.next()) {
                System.out.println("Department: "+rs.getString("department_name"));
                System.out.println("ID: "+rs.getInt("employee_id"));
                System.out.println("Name: "+rs.getString("employee_name"));
                System.out.println("Salary: "+rs.getDouble("salary"));
                System.out.println("Role: "+rs.getString("role"));
                System.out.println("--------------------");
            }
        } catch(SQLException ex) {
            ex.printStackTrace();
        }
    }
    public void searchEmployeeById(int id) {
        String sql = "SELECT * FROM employees WHERE employee_id=?";
        try(Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1,id);
            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()) {
                    System.out.println("Employee ID: "+rs.getInt("employee_id"));
                    System.out.println("Name: "+rs.getString("employee_name"));
                    System.out.println("Salary: "+rs.getDouble("salary"));
                    System.out.println("Department ID: "+rs.getInt("department_id"));
                    System.out.println("Role: "+rs.getString("role"));
                } else {
                    System.out.println("Employee not found");
                }
            }
        } catch(SQLException ex) {
            ex.printStackTrace();
        }
    }
    public void displayEmployeesWithDepartmentNames() {
        String sql = "SELECT e.employee_name,d.department_name FROM employees e JOIN departments d ON e.department_id=d.department_id";
        try(Connection con = DBConnection.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while(rs.next()) {
                System.out.println("Employee: "+rs.getString("employee_name")+" | Department: "+rs.getString("department_name"));
            }
        } catch(SQLException ex) {
            ex.printStackTrace();
        }
    }
    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employees";
        try(Connection con = DBConnection.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while(rs.next()) {
                int id = rs.getInt("employee_id");
                String name = rs.getString("employee_name");
                double salary = rs.getDouble("salary");
                int deptId = rs.getInt("department_id");
                String role = rs.getString("role");
                Employee e;
                switch(role) {
                    case "Developer":
                        e = new Developer(id,name,salary,deptId);
                        break;
                    case "Tester":
                        e = new Tester(id,name,salary,deptId);
                        break;
                    case "Manager":
                        e = new Manager(id,name,salary,deptId);
                        break;
                    default:
                        e = new Employee(id,name,salary,deptId);
                }
                list.add(e);
            }
        } catch(SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }
    public void calculateEmployeeBonuses() {
        List<Employee> employees = getAllEmployees();
        for(Employee e : employees) {
            System.out.println("Employee: "+e.getEmployeeName());
            System.out.println("Role: "+e.getRole());
            System.out.println("Salary: "+e.getSalary());
            System.out.println("Bonus: "+e.calculateBonus());
            System.out.println("--------------------");
        }
    }
}