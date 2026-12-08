import java.sql.*;
import java.util.*;

class Employee {
    private int empId;
    private String empName;
    private String department;
    private double salary;

    Employee() {}

    Employee(int empId, String empName, String department, double salary) {
        this.empId = empId;
        this.empName = empName;
        this.department = department;
        this.salary = salary;
    }

    int getEmpId() { return empId; }
    void setEmpId(int empId) { this.empId = empId; }
    String getEmpName() { return empName; }
    void setEmpName(String empName) { this.empName = empName; }
    String getDepartment() { return department; }
    void setDepartment(String department) { this.department = department; }
    double getSalary() { return salary; }
    void setSalary(double salary) { this.salary = salary; }
}

class DBConnection {
    static final String URL = "jdbc:mysql://localhost:3306/company_db";
    static final String USER = "root";
    static final String PASS = "root";

    static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
}

class EmployeeDAO {
    void insertEmployee(Employee emp) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO employees (emp_name, department, salary) VALUES (?, ?, ?)"
        );
        ps.setString(1, emp.getEmpName());
        ps.setString(2, emp.getDepartment());
        ps.setDouble(3, emp.getSalary());
        ps.executeUpdate();
        con.close();
    }

    List<Employee> getAllEmployees() throws Exception {
        List<Employee> list = new ArrayList<>();
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM employees");
        while (rs.next()) {
            list.add(new Employee(
                rs.getInt("emp_id"),
                rs.getString("emp_name"),
                rs.getString("department"),
                rs.getDouble("salary")
            ));
        }
        con.close();
        return list;
    }

    Employee getEmployeeById(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM employees WHERE emp_id = ?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        Employee emp = null;
        if (rs.next()) {
            emp = new Employee(
                rs.getInt("emp_id"),
                rs.getString("emp_name"),
                rs.getString("department"),
                rs.getDouble("salary")
            );
        }
        con.close();
        return emp;
    }

    boolean updateSalary(int id, double salary) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("UPDATE employees SET salary = ? WHERE emp_id = ?");
        ps.setDouble(1, salary);
        ps.setInt(2, id);
        int rows = ps.executeUpdate();
        con.close();
        return rows > 0;
    }

    boolean deleteEmployee(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("DELETE FROM employees WHERE emp_id = ?");
        ps.setInt(1, id);
        int rows = ps.executeUpdate();
        con.close();
        return rows > 0;
    }
}

class EmployeeService {
    EmployeeDAO dao = new EmployeeDAO();

    void addEmployee(String name, String dept, double salary) throws Exception {
        if (salary < 0) {
            System.out.println("Invalid salary.");
            return;
        }
        Employee emp = new Employee(0, name, dept, salary);
        dao.insertEmployee(emp);
        System.out.println("Employee inserted successfully.");
    }

    void showAllEmployees() throws Exception {
        List<Employee> list = dao.getAllEmployees();
        for (Employee e : list) {
            System.out.println(e.getEmpId() + " | " + e.getEmpName() + " | " + e.getDepartment() + " | " + e.getSalary());
        }
    }

    void findEmployee(int id) throws Exception {
        Employee e = dao.getEmployeeById(id);
        if (e != null) {
            System.out.println(e.getEmpId() + " | " + e.getEmpName() + " | " + e.getDepartment() + " | " + e.getSalary());
        } else {
            System.out.println("Employee not found.");
        }
    }

    void modifySalary(int id, double salary) throws Exception {
        if (salary < 0) {
            System.out.println("Invalid salary.");
            return;
        }
        boolean updated = dao.updateSalary(id, salary);
        System.out.println(updated ? "Salary updated successfully." : "Employee not found.");
    }

    void removeEmployee(int id) throws Exception {
        boolean deleted = dao.deleteEmployee(id);
        System.out.println(deleted ? "Employee deleted successfully." : "Employee not found.");
    }
}

class Main {
    public static void main(String[] args) throws Exception {
        EmployeeService service = new EmployeeService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Insert Employee");
            System.out.println("2. Retrieve All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Enter name: ");
                String name = sc.nextLine();
                System.out.print("Enter department: ");
                String dept = sc.nextLine();
                System.out.print("Enter salary: ");
                double salary = sc.nextDouble();
                service.addEmployee(name, dept, salary);
            } else if (ch == 2) {
                service.showAllEmployees();
            } else if (ch == 3) {
                System.out.print("Enter employee ID: ");
                int id = sc.nextInt();
                service.findEmployee(id);
            } else if (ch == 4) {
                System.out.print("Enter employee ID: ");
                int id = sc.nextInt();
                System.out.print("Enter new salary: ");
                double salary = sc.nextDouble();
                service.modifySalary(id, salary);
            } else if (ch == 5) {
                System.out.print("Enter employee ID: ");
                int id = sc.nextInt();
                service.removeEmployee(id);
            } else if (ch == 6) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }
}
