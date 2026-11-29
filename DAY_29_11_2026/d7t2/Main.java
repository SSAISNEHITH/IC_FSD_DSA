
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeDAO dao = new EmployeeDAO();

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("  EMPLOYEE SALARY MANAGEMENT");
            System.out.println("=================================");

            System.out.println("1. Insert Employee");
            System.out.println("2. Search Employee");
            System.out.println("3. Update Salary");
            System.out.println("4. Increase Salary by Percentage");
            System.out.println("5. Exit");

            System.out.print("\nEnter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Designation: ");
                    String designation = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    Employee emp = new Employee(
                        id, name, designation, salary, department
                    );

                    dao.insertEmployee(emp);

                    break;

                case 2:

                    System.out.print("Enter Employee ID: ");
                    int searchId = sc.nextInt();

                    Employee found = dao.getEmployeeById(searchId);

                    if (found != null) {
                        found.displayDetails();
                    }
                    else {
                        System.out.println("Employee Not Found!");
                    }

                    break;

                case 3:

                    System.out.print("Enter Employee ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Salary: ");
                    double newSalary = sc.nextDouble();

                    dao.updateSalary(updateId, newSalary);

                    Employee updated = dao.getEmployeeById(updateId);

                    if (updated != null) {
                        updated.displayDetails();
                    }

                    break;

                case 4:

                    System.out.print("Enter Employee ID: ");
                    int percentageId = sc.nextInt();

                    System.out.print("Enter Increment Percentage: ");
                    double percentage = sc.nextDouble();

                    dao.updateSalary(percentageId, percentage, true);

                    Employee updatedEmp =
                        dao.getEmployeeById(percentageId);

                    if (updatedEmp != null) {
                        updatedEmp.displayDetails();
                    }

                    break;

                case 5:

                    System.out.println("Thank You!");
                    System.out.println("Program Exited Successfully.");

                    break;

                default:

                    System.out.println("Invalid Choice! Try Again.");

            }

        } while (choice != 5);

        sc.close();
    }
}
