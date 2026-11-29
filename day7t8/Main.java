import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();
        while(true) {
            System.out.println("\n1. Insert Employee");
            System.out.println("2. Display Employees Department Wise");
            System.out.println("3. Search Employee By ID");
            System.out.println("4. Display Employee Names With Department Names");
            System.out.println("5. Calculate Employee Bonuses");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            switch(choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();
                    System.out.print("Enter Department ID (1-Development, 2-Testing, 3-Management): ");
                    int deptId = sc.nextInt();
                    System.out.println("Select Role: 1.Developer 2.Tester 3.Manager");
                    int role = sc.nextInt();
                    Employee e;
                    if(role == 1) {
                        e = new Developer(0,name,salary,deptId);
                    } else if(role == 2) {
                        e = new Tester(0,name,salary,deptId);
                    } else if(role == 3) {
                        e = new Manager(0,name,salary,deptId);
                    } else {
                        System.out.println("Invalid Role");
                        break;
                    }
                    dao.insertEmployee(e);
                    break;
                case 2:
                    dao.displayEmployeesDepartmentWise();
                    break;
                case 3:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    dao.searchEmployeeById(id);
                    break;
                case 4:
                    dao.displayEmployeesWithDepartmentNames();
                    break;
                case 5:
                    dao.calculateEmployeeBonuses();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}