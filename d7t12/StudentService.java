import java.util.ArrayList;

public class StudentService {

    StudentDAO dao = new StudentDAO();

    ArrayList<Student> students = new ArrayList<>();

    // Load Students From Database

    public void loadStudents() {

        students = dao.getAllStudents();

        System.out.println("Students loaded successfully!");
    }

    // 1. Add Student

    public void addStudent(Student s) {

        if (dao.insertStudent(s)) {

            students.add(s);

            System.out.println("Student inserted successfully!");

        } else {

            System.out.println("Student insertion failed!");
        }
    }

    // 2. Display All Students

    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }

        System.out.println("\nID | Name | Department | Age | Marks");

        for (Student s : students) {

            s.display();
        }
    }

    // 3. Search Student By ID

    public void searchStudent(int id) {

        for (Student s : students) {

            if (s.getStudentId() == id) {

                System.out.println("Student Found:");

                s.display();

                return;
            }
        }

        System.out.println("Student not found!");
    }

    // 4. Display Students By Department

    public void displayByDepartment(String department) {

        boolean found = false;

        for (Student s : students) {

            if (s.getDepartment().equalsIgnoreCase(department)) {

                s.display();

                found = true;
            }
        }

        if (!found) {
            System.out.println("No students in this department!");
        }
    }

    // 5. Update Student Marks

    public void updateMarks(int id, double marks) {

        for (Student s : students) {

            if (s.getStudentId() == id) {

                if (dao.updateMarks(id, marks)) {

                    s.setMarks(marks);

                    System.out.println("Marks updated successfully!");

                } else {

                    System.out.println("Database update failed!");
                }

                return;
            }
        }

        System.out.println("Student not found!");
    }

    // 6. Delete Student

    public void deleteStudent(int id) {

        for (Student s : students) {

            if (s.getStudentId() == id) {

                if (dao.deleteStudent(id)) {

                    students.remove(s);

                    System.out.println("Student deleted successfully!");

                } else {

                    System.out.println("Database deletion failed!");
                }

                return;
            }
        }

        System.out.println("Student not found!");
    }

    // 7. Total Number Of Students

    public void totalStudents() {

        System.out.println("Total Students: " + students.size());
    }
}