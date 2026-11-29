public class Tester extends Employee {
    public Tester(int employeeId, String employeeName, double salary, int departmentId) {
        super(employeeId, employeeName, salary, departmentId);
    }
    @Override
    public double calculateBonus() {
        return salary * 0.08;
    }
    @Override
    public String getRole() {
        return "Tester";
    }
}