
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class StudentManagementAraryList {

    ArrayList<Integer> id = new ArrayList<>();
    ArrayList<String> name = new ArrayList<>();
    ArrayList<Integer> marks = new ArrayList<>();

    void addInfo(int studentId, String studentName, int studentMarks) {
        id.add(studentId);
        name.add(studentName);
        marks.add(studentMarks);
        System.out.println("Student Added Successfully");
    }

    void dispaly() {
        System.out.println("\n<------ Student Details ------>");

        for (int i = 0; i < id.size(); i++) {
            System.out.println("ID = " + id.get(i));
            System.out.println("Name = " + name.get(i));
            System.out.println("Marks = " + marks.get(i));
        }

        System.out.println("Total Students = " + id.size());
    }

    void Searchint(int studentId, String studentName, int studentMarks) {

        if (id.contains(studentId)) {
            int index = id.indexOf(studentId);

            System.out.println("Student Exists");
            System.out.println("ID = " + id.get(index));
            System.out.println("Name = " + name.get(index));
            System.out.println("Marks = " + marks.get(index));
        } else {
            System.out.println("Student Not Found");
        }
    }

    void updata(int studentId, String studentName, int studentMarks) {

        if (id.contains(studentId)) {
            int index = id.indexOf(studentId);

            name.set(index, studentName);
            marks.set(index, studentMarks);

            System.out.println("Student Updated Successfully");
        } else {
            System.out.println("Student Not Found");
        }
    }

    void remove(int studentId, String studentName, int studentMarks) {

        if (id.contains(studentId)) {
            int index = id.indexOf(studentId);

            id.remove(index);
            name.remove(index);
            marks.remove(index);

            System.out.println("Student Removed Successfully");
        } else {
            System.out.println("Student Not Found");
        }

        dispaly();
    }

    void Attendance(int studentId, String studentName, int studentMarks) {

        if (id.contains(studentId)) {
            int index = id.indexOf(studentId);

            System.out.println("The Student Is Present");
            System.out.println("Student Name = " + name.get(index));
        } else {
            System.out.println("The Student Is Absent");
        }

    }

    void Sorting() {

        if (marks.isEmpty()) {
            System.out.println("No Student Records Found");
            return;
        }

        ArrayList<String> sortedName = new ArrayList<>(name);

        Collections.sort(sortedName);

        System.out.println("----- Alphabetical Order -----");
        System.out.println(sortedName);

        Collections.reverse(sortedName);

        System.out.println("----- Reverse Order -----");
        System.out.println(sortedName);

        System.out.println("Highest Marks = " + Collections.max(marks));
        System.out.println("Lowest Marks = " + Collections.min(marks));

        double total = 0;

        for (int mark : marks) {
            total += mark;
        }

        double average = total / marks.size();

        System.out.println("Average Marks = " + average);

        int count = 0;

        for (int mark : marks) {
            if (mark > 75) {
                count++;
            }
        }

        System.out.println("Students Scored Above 75 = " + count);
    }

    void option() {

        Scanner scr = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Remove Student");
            System.out.println("6. Attendance");
            System.out.println("7. Sorting and Statistics");
            System.out.println("0. Exit");

            System.out.print("Enter Your Choice: ");
            choice = scr.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int studentId = scr.nextInt();

                    scr.nextLine();

                    System.out.print("Enter Student Name: ");
                    String studentName = scr.nextLine();

                    System.out.print("Enter Student Marks: ");
                    int studentMarks = scr.nextInt();

                    addInfo(studentId, studentName, studentMarks);
                    break;

                case 2:
                    dispaly();
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int searchId = scr.nextInt();

                    Searchint(searchId, "", 0);
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    int updateId = scr.nextInt();

                    scr.nextLine();

                    System.out.print("Enter New Student Name: ");
                    String updateName = scr.nextLine();

                    System.out.print("Enter New Marks: ");
                    int updateMarks = scr.nextInt();

                    updata(updateId, updateName, updateMarks);
                    break;

                case 5:
                    System.out.print("Enter Student ID: ");
                    int removeId = scr.nextInt();

                    remove(removeId, "", 0);
                    break;

                case 6:
                    System.out.print("Enter Student ID: ");
                    int attendanceId = scr.nextInt();

                    Attendance(attendanceId, "", 0);
                    break;

                case 7:
                    Sorting();
                    break;

                case 0:
                    System.out.println("Program Closed Successfully!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 0);
    }

    public static void main(String[] args) {

        StudentManagementAraryList st =
                new StudentManagementAraryList();

        st.option();
    }
}