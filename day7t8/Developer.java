public class Developer extends Employee {
    public Developer(int employeeId, String employeeName, double salary, int departmentId) {
        super(employeeId, employeeName, salary, departmentId);
    }
    @Override
    public double calculateBonus() {
        return salary * 0.10;
    }
    @Override
    public String getRole() {
        return "Developer";
    }
}