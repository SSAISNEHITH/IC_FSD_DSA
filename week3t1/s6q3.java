import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Student {
    int id;
    String name;
    String course;

    Student(int id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Course: " + course;
    }
}

public class s6q3 {
    public static void main(String[] args) {
        ArrayList<Student> studentList = new ArrayList<>();
        HashMap<Integer, Student> studentMap = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("
1. Add  2. Search  3. Update  4. Delete  5. Display All  6. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    if (studentMap.containsKey(id)) {
                        System.out.println("Student ID already exists.");
                        break;
                    }
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();
                    Student s = new Student(id, name, course);
                    studentList.add(s);
                    studentMap.put(id, s);
                    System.out.println("Student added.");
                    break;

                case 2:
                    System.out.print("Enter Student ID to search: ");
                    int searchId = sc.nextInt();
                    Student found = studentMap.get(searchId);
                    System.out.println(found != null ? found : "Student not found.");
                    break;

                case 3:
                    System.out.print("Enter Student ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    Student toUpdate = studentMap.get(updateId);
                    if (toUpdate != null) {
                        System.out.print("Enter New Name: ");
                        toUpdate.name = sc.nextLine();
                        System.out.print("Enter New Course: ");
                        toUpdate.course = sc.nextLine();
                        System.out.println("Record updated.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID to delete: ");
                    int delId = sc.nextInt();
                    Student removed = studentMap.remove(delId);
                    if (removed != null) {
                        studentList.remove(removed);
                        System.out.println("Record deleted.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 5:
                    if (studentList.isEmpty()) {
                        System.out.println("No records available.");
                    } else {
                        for (Student st : studentList) System.out.println(st);
                    }
                    break;

                case 6:
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
