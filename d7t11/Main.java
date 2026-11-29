import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService service = new StudentService();

        // Load database records into ArrayList
        service.loadStudents();

        int choice;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student By ID");
            System.out.println("4. Display Students By Department");
            System.out.println("5. Update Student Marks");
            System.out.println("6. Delete Student");
            System.out.println("7. Total Number Of Students");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    Student s = new Student(
                        id, name, dept, age, marks
                    );

                    service.addStudent(s);

                    break;

                case 2:

                    service.displayStudents();

                    break;

                case 3:

                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();

                    service.searchStudent(searchId);

                    break;

                case 4:

                    sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    service.displayByDepartment(department);

                    break;

                case 5:

                    System.out.print("Enter Student ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Marks: ");
                    double newMarks = sc.nextDouble();

                    if (newMarks < 0 || newMarks > 100) {
                        System.out.println("Enter marks between 0 and 100!");
                        break;
                    }

                    service.updateMarks(updateId, newMarks);

                    break;

                case 6:

                    System.out.print("Enter Student ID: ");
                    int deleteId = sc.nextInt();

                    service.deleteStudent(deleteId);

                    break;

                case 7:

                    service.totalStudents();

                    break;

                case 8:

                    System.out.println("Thank you!");

                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}
