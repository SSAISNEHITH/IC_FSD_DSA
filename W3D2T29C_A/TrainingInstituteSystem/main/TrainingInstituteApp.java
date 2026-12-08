package main;

import service.InstituteService;
import util.DBConnection;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TrainingInstituteApp {
    public static void main(String[] args) {
        DBConnection.initializeDatabase();

        InstituteService service = new InstituteService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==========================================");
            System.out.println("   TRAINING INSTITUTE MANAGEMENT SYSTEM   ");
            System.out.println("==========================================");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Enroll Student in Course");
            System.out.println("4. Display All Students");
            System.out.println("5. Display All Courses");
            System.out.println("6. Search Student by ID");
            System.out.println("7. Update Student Details");
            System.out.println("8. Delete Student");
            System.out.println("9. Display Enrolled Students & Pending Fees");
            System.out.println("10. Display Total Amount Collected per Course");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            try {
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();
                        System.out.print("Enter Phone: ");
                        String phone = sc.nextLine();
                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();
                        service.addStudent(name, email, phone, dept);
                    }
                    case 2 -> {
                        System.out.print("Enter Course Name: ");
                        String cName = sc.nextLine();
                        System.out.print("Enter Course Fee: ");
                        double fee = sc.nextDouble();
                        System.out.print("Enter Duration (months): ");
                        int duration = sc.nextInt();
                        service.addCourse(cName, fee, duration);
                    }
                    case 3 -> {
                        System.out.print("Enter Student ID: ");
                        int sId = sc.nextInt();
                        System.out.print("Enter Course ID: ");
                        int cId = sc.nextInt();
                        System.out.print("Enter Amount Paid: ");
                        double paid = sc.nextDouble();
                        service.enrollStudent(sId, cId, paid);
                    }
                    case 4 -> service.displayAllStudents();
                    case 5 -> service.displayAllCourses();
                    case 6 -> {
                        System.out.print("Enter Student ID to search: ");
                        int id = sc.nextInt();
                        service.searchStudentById(id);
                    }
                    case 7 -> {
                        System.out.print("Enter Student ID to update: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter New Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter New Email: ");
                        String email = sc.nextLine();
                        System.out.print("Enter New Phone: ");
                        String phone = sc.nextLine();
                        System.out.print("Enter New Department: ");
                        String dept = sc.nextLine();
                        service.updateStudent(id, name, email, phone, dept);
                    }
                    case 8 -> {
                        System.out.print("Enter Student ID to delete: ");
                        int id = sc.nextInt();
                        service.deleteStudent(id);
                    }
                    case 9 -> service.displayEnrollmentsAndPendingFees();
                    case 10 -> service.displayTotalCollectedPerCourse();
                    case 0 -> {
                        System.out.println("Exiting application...");
                        sc.close();
                        return;
                    }
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.err.println("Invalid input type. Please enter numbers where required.");
                sc.nextLine();
            }
        }
    }
}
