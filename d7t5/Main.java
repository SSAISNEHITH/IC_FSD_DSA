
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LibraryDAO dao = new LibraryDAO();

        while (true) {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Register Student");
            System.out.println("4. Register Faculty");
            System.out.println("5. Search Book");
            System.out.println("6. Issue Book");
            System.out.println("7. Return Book");
            System.out.println("8. Display Available Books");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Available Copies: ");
                    int copies = sc.nextInt();

                    Book book = new Book(0, name, author, copies);
                    dao.addBook(book);
                    break;

                case 2:
                    dao.displayBooks();
                    break;

                case 3:
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String studentName = sc.nextLine();

                    System.out.print("Enter Member ID: ");
                    int studentId = sc.nextInt();

                    LibraryMember student =
                        new StudentMember(studentId, studentName);

                    dao.registerMember(student);
                    break;

                case 4:
                    sc.nextLine();

                    System.out.print("Enter Faculty Name: ");
                    String facultyName = sc.nextLine();

                    System.out.print("Enter Member ID: ");
                    int facultyId = sc.nextInt();

                    LibraryMember faculty =
                        new FacultyMember(facultyId, facultyName);

                    dao.registerMember(faculty);
                    break;

                case 5:
                    System.out.print("Enter Book ID: ");
                    int searchId = sc.nextInt();

                    dao.searchBook(searchId);
                    break;

                case 6:
                    System.out.print("Enter Book ID to issue: ");
                    int issueId = sc.nextInt();

                    dao.issueBook(issueId);
                    break;

                case 7:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = sc.nextInt();

                    dao.returnBook(returnId);
                    break;

                case 8:
                    dao.displayAvailableBooks();
                    break;

                case 9:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}