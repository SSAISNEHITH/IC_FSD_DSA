public class Employee {
    protected int employeeId;
    protected String employeeName;
    protected double salary;
    protected int departmentId;
    public Employee(int employeeId, String employeeName, double salary, int departmentId) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
        this.departmentId = departmentId;
    }
    public double calculateBonus() {
        return salary * 0.05;
    }
    public String getRole() {
        return "Employee";
    }
    public int getEmployeeId() {
        return employeeId;
    }
    public String getEmployeeName() {
        return employeeName;
    }
    public double getSalary() {
        return salary;
    }
    public int getDepartmentId() {
        return departmentId;
    }
}