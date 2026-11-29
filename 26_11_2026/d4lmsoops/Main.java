import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Scanner;

class Book {
    int bookId;
    String bookName;
    String author;
    String category;
    int availableCopies;

    Book(int bookId, String bookName, String author, String category, int availableCopies) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.category = category;
        if (availableCopies >= 0) {
            this.availableCopies = availableCopies;
        } else {
            this.availableCopies = 0;
        }
    }

    int getBookId() {
        return bookId;
    }

    String getBookName() {
        return bookName;
    }

    String getAuthor() {
        return author;
    }

    String getCategory() {
        return category;
    }

    int getAvailableCopies() {
        return availableCopies;
    }

    void setAvailableCopies(int copies) {
        if (copies >= 0) {
            availableCopies = copies;
        } else {
            System.out.println("Copies cannot be negative!");
        }
    }

    void displayBookInfo() {
        System.out.println("ID: " + bookId + " | Name: " + bookName + " | Author: " + author
                + " | Category: " + category + " | Available Copies: " + availableCopies);
    }
}

class LibraryMember {
    int memberId;
    String memberName;
    String contactNumber;

    LibraryMember(int memberId, String memberName, String contactNumber) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.contactNumber = contactNumber;
    }

    int getMemberId() {
        return memberId;
    }

    String getMemberName() {
        return memberName;
    }

    String getContactNumber() {
        return contactNumber;
    }

    void displayMemberDetails() {
        System.out.println("Member ID: " + memberId + " | Name: " + memberName + " | Contact: " + contactNumber);
    }
}

class Student extends LibraryMember {
    String department;
    int year;

    Student(int memberId, String memberName, String contactNumber, String department, int year) {
        super(memberId, memberName, contactNumber);
        this.department = department;
        this.year = year;
    }

    @Override
    void displayMemberDetails() {
        System.out.println("Student ID: " + memberId + " | Name: " + memberName
                + " | Contact: " + contactNumber + " | Dept: " + department + " | Year: " + year);
    }
}

class Faculty extends LibraryMember {
    String department;
    String designation;

    Faculty(int memberId, String memberName, String contactNumber, String department, String designation) {
        super(memberId, memberName, contactNumber);
        this.department = department;
        this.designation = designation;
    }

    @Override
    void displayMemberDetails() {
        System.out.println("Faculty ID: " + memberId + " | Name: " + memberName
                + " | Contact: " + contactNumber + " | Dept: " + department + " | Designation: " + designation);
    }
}

class IssueRecord {
    int issueId;
    int memberId;
    int bookId;
    String bookName;
    String status;

    IssueRecord(int issueId, int memberId, int bookId, String bookName, String status) {
        this.issueId = issueId;
        this.memberId = memberId;
        this.bookId = bookId;
        this.bookName = bookName;
        this.status = status;
    }

    int getIssueId() {
        return issueId;
    }

    int getMemberId() {
        return memberId;
    }

    int getBookId() {
        return bookId;
    }

    String getBookName() {
        return bookName;
    }

    String getStatus() {
        return status;
    }

    void setStatus(String status) {
        this.status = status;
    }

    void displayRecord() {
        System.out.println("Issue ID: " + issueId + " | Member ID: " + memberId
                + " | Book ID: " + bookId + " | Book: " + bookName + " | Status: " + status);
    }
}

abstract class LibraryOperations {
    abstract void addBook(Book book);

    abstract void displayBooks();

    abstract void issueBook(int bookId, int memberId);

    abstract void returnBook(int bookId, int memberId);
}

class Library extends LibraryOperations {
    ArrayList<Book> bookList = new ArrayList<>();
    ArrayList<LibraryMember> memberList = new ArrayList<>();
    HashMap<Integer, Book> bookMap = new HashMap<>();
    LinkedHashMap<Integer, IssueRecord> issueRecords = new LinkedHashMap<>();
    HashSet<Integer> issuedBookIds = new HashSet<>();

    int nextMemberId = 1001;
    int nextIssueId = 1;

    @Override
    void addBook(Book book) {
        if (bookMap.containsKey(book.getBookId())) {
            System.out.println("Book ID already exists! Could not add book.");
            return;
        }
        bookList.add(book);
        bookMap.put(book.getBookId(), book);
        System.out.println("Book Added Successfully!");
    }

    @Override
    void displayBooks() {
        System.out.println("\n--- All Books ---");
        if (bookList.isEmpty()) {
            System.out.println("No books in library.");
        } else {
            for (Book b : bookList) {
                b.displayBookInfo();
            }
        }
        System.out.println("Total Books: " + bookList.size());

        System.out.println("Books with 0 available copies:");
        boolean anyZero = false;
        for (Book b : bookList) {
            if (b.getAvailableCopies() == 0) {
                System.out.println("- " + b.getBookName() + " (ID: " + b.getBookId() + ")");
                anyZero = true;
            }
        }
        if (!anyZero) {
            System.out.println("None");
        }
    }

    void searchBook(int bookId) {
        Book b = bookMap.get(bookId);
        if (b != null) {
            b.displayBookInfo();
        } else {
            System.out.println("Book not found with ID: " + bookId);
        }
    }

    void registerStudent(String name, String contact, String dept, int year) {
        int id = nextMemberId++;
        Student s = new Student(id, name, contact, dept, year);
        memberList.add(s);
        System.out.println("Student registered successfully! Member ID: " + id);
    }

    void registerFaculty(String name, String contact, String dept, String designation) {
        int id = nextMemberId++;
        Faculty f = new Faculty(id, name, contact, dept, designation);
        memberList.add(f);
        System.out.println("Faculty registered successfully! Member ID: " + id);
    }

    void displayAllMembers() {
        System.out.println("\n--- Registered Members ---");
        if (memberList.isEmpty()) {
            System.out.println("No members registered yet.");
            return;
        }
        for (LibraryMember m : memberList) {
            m.displayMemberDetails();
        }
    }

    LibraryMember findMemberById(int memberId) {
        for (LibraryMember m : memberList) {
            if (m.getMemberId() == memberId) {
                return m;
            }
        }
        return null;
    }

    void searchMember(int memberId) {
        LibraryMember m = findMemberById(memberId);
        if (m != null) {
            m.displayMemberDetails();
        } else {
            System.out.println("Member not found with ID: " + memberId);
        }
    }

    @Override
    void issueBook(int bookId, int memberId) {
        LibraryMember member = findMemberById(memberId);
        if (member == null) {
            System.out.println("Member not found!");
            return;
        }

        Book book = bookMap.get(bookId);
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (book.getAvailableCopies() <= 0) {
            System.out.println("No copies available for this book!");
            return;
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);

        int issueId = nextIssueId++;
        IssueRecord record = new IssueRecord(issueId, memberId, bookId, book.getBookName(), "ISSUED");
        issueRecords.put(issueId, record);
        issuedBookIds.add(bookId);

        System.out.println("Book Issued Successfully!");
        System.out.println("Member: " + member.getMemberName());
        System.out.println("Book: " + book.getBookName());
        System.out.println("Available Copies: " + book.getAvailableCopies());
    }

    @Override
    void returnBook(int bookId, int memberId) {
        IssueRecord activeRecord = null;
        for (IssueRecord rec : issueRecords.values()) {
            if (rec.getMemberId() == memberId && rec.getBookId() == bookId && rec.getStatus().equals("ISSUED")) {
                activeRecord = rec;
                break;
            }
        }

        if (activeRecord == null) {
            System.out.println("No active issue record found for this member and book!");
            return;
        }

        activeRecord.setStatus("RETURNED");

        Book book = bookMap.get(bookId);
        if (book != null) {
            book.setAvailableCopies(book.getAvailableCopies() + 1);
        }

        boolean stillIssued = false;
        for (IssueRecord rec : issueRecords.values()) {
            if (rec.getBookId() == bookId && rec.getStatus().equals("ISSUED")) {
                stillIssued = true;
                break;
            }
        }
        if (!stillIssued) {
            issuedBookIds.remove(bookId);
        }

        System.out.println("Book Returned Successfully!");
    }

    void displayIssuedBooks(boolean onlyActive) {
        System.out.println("\n--- Issue Records ---");
        boolean found = false;
        for (IssueRecord rec : issueRecords.values()) {
            if (!onlyActive || rec.getStatus().equals("ISSUED")) {
                rec.displayRecord();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching issue records found.");
        }
    }

    void generateLibraryReport() {
        int activeIssues = 0;
        for (IssueRecord rec : issueRecords.values()) {
            if (rec.getStatus().equals("ISSUED")) {
                activeIssues++;
            }
        }

        int totalCopies = 0;
        for (Book b : bookList) {
            totalCopies += b.getAvailableCopies();
        }

        System.out.println("\n--- Library Report ---");
        System.out.println("Total Books Registered: " + bookList.size());
        System.out.println("Total Registered Members: " + memberList.size());
        System.out.println("Total Active Issue Records: " + activeIssues);
        System.out.println("Total Available Book Copies: " + totalCopies);
        System.out.println("Books Currently Unavailable (0 copies):");
        boolean noneUnavailable = true;
        for (Book b : bookList) {
            if (b.getAvailableCopies() == 0) {
                System.out.println("- " + b.getBookName() + " (ID: " + b.getBookId() + ")");
                noneUnavailable = false;
            }
        }
        if (noneUnavailable) {
            System.out.println("None");
        }
    }
}

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();
        int choice;

        do {
            System.out.println("\n========================================");
            System.out.println("          LIBRARY MANAGEMENT SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Register Student");
            System.out.println("5. Register Faculty");
            System.out.println("6. Display All Members");
            System.out.println("7. Search Member");
            System.out.println("8. Issue Book");
            System.out.println("9. Return Book");
            System.out.println("10. Display Issued Books");
            System.out.println("11. Generate Library Report");
            System.out.println("12. Exit");
            System.out.print("Enter Your Choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int bookId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter Book Name: ");
                    String bookName = scanner.nextLine();
                    System.out.print("Enter Author Name: ");
                    String author = scanner.nextLine();
                    System.out.print("Enter Category: ");
                    String category = scanner.nextLine();
                    System.out.print("Enter Available Copies: ");
                    int copies = scanner.nextInt();
                    scanner.nextLine();

                    Book newBook = new Book(bookId, bookName, author, category, copies);
                    library.addBook(newBook);
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    System.out.print("Enter Book ID to search: ");
                    int searchBookId = scanner.nextInt();
                    scanner.nextLine();
                    library.searchBook(searchBookId);
                    break;

                case 4:
                    System.out.print("Enter Student Name: ");
                    String sName = scanner.nextLine();
                    System.out.print("Enter Contact Number: ");
                    String sContact = scanner.nextLine();
                    System.out.print("Enter Department: ");
                    String sDept = scanner.nextLine();
                    System.out.print("Enter Year: ");
                    int year = scanner.nextInt();
                    scanner.nextLine();

                    library.registerStudent(sName, sContact, sDept, year);
                    break;

                case 5:
                    System.out.print("Enter Faculty Name: ");
                    String fName = scanner.nextLine();
                    System.out.print("Enter Contact Number: ");
                    String fContact = scanner.nextLine();
                    System.out.print("Enter Department: ");
                    String fDept = scanner.nextLine();
                    System.out.print("Enter Designation: ");
                    String designation = scanner.nextLine();

                    library.registerFaculty(fName, fContact, fDept, designation);
                    break;

                case 6:
                    library.displayAllMembers();
                    break;

                case 7:
                    System.out.print("Enter Member ID to search: ");
                    int searchMemberId = scanner.nextInt();
                    scanner.nextLine();
                    library.searchMember(searchMemberId);
                    break;

                case 8:
                    System.out.print("Enter Member ID: ");
                    int issueMemberId = scanner.nextInt();
                    System.out.print("Enter Book ID: ");
                    int issueBookId = scanner.nextInt();
                    scanner.nextLine();

                    library.issueBook(issueBookId, issueMemberId);
                    break;

                case 9:
                    System.out.print("Enter Member ID: ");
                    int returnMemberId = scanner.nextInt();
                    System.out.print("Enter Book ID: ");
                    int returnBookId = scanner.nextInt();
                    scanner.nextLine();

                    library.returnBook(returnBookId, returnMemberId);
                    break;

                case 10:
                    System.out.print("Show only active issues? (yes/no): ");
                    String ans = scanner.nextLine();
                    boolean onlyActive = ans.equalsIgnoreCase("yes");
                    library.displayIssuedBooks(onlyActive);
                    break;

                case 11:
                    library.generateLibraryReport();
                    break;

                case 12:
                    System.out.println("Exiting... Bye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 12);

        scanner.close();
    }
}