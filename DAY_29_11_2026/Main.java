package DAY_29_11_2026;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        Student s1 = new Student(id, name, age, dept, email);
        dao.insertStudent(s1);

        ArrayList<Student> students = dao.getAllStudents();
        System.out.println("\n--- All Students ---");
        for (int i = 0; i < students.size(); i++) {
            Student st = students.get(i);
            st.displayDetails();
        }

        sc.close();
    }
}