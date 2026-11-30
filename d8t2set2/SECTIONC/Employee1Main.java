package SECTIONC;


class Employee1 {
    int employeeId;
    String employeeName;
    double basicSalary;

    Employee1(int employeeId, String employeeName, double basicSalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
    }

    double calculateSalary() {
        return basicSalary;
    }
}

class Developer extends Employee1 {

    Developer(int employeeId, String employeeName, double basicSalary) {
        super(employeeId, employeeName, basicSalary);
    }

    @Override
    double calculateSalary() {
        return basicSalary + (basicSalary * 0.10);
    }
}

public class Employee1Main {
    public static void main(String[] args) {
        Developer d = new Developer(101, "Sai", 30000);
        System.out.println("Employee ID: " + d.employeeId);
        System.out.println("Employee Name: " + d.employeeName);
        System.out.println("Final Salary: " + d.calculateSalary());
    }
}
