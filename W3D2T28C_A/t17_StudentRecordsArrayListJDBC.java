import java.sql.*;
import java.util.*;

class Student {
    int studentId;
    String studentName;
    String department;
    double marks;

    Student(int studentId, String studentName, String department, double marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.marks = marks;
    }
}

class StudentRecordsArrayListJDBC {
    static final String URL = "jdbc:mysql://localhost:3306/college_db";
    static final String USER = "root";
    static final String PASS = "root";

    static ArrayList<Student> loadStudents(Connection con) throws Exception {
        ArrayList<Student> list = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");
        while (rs.next()) {
            list.add(new Student(
                rs.getInt("student_id"),
                rs.getString("student_name"),
                rs.getString("department"),
                rs.getDouble("marks")
            ));
        }
        return list;
    }

    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = loadStudents(con);

        while (true) {
            System.out.println("\n1. Display All Students");
            System.out.println("2. Search Students by Department");
            System.out.println("3. Find Student with Highest Marks");
            System.out.println("4. Insert New Student & Refresh List");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                for (Student s : students) {
                    System.out.println(s.studentId + " | " + s.studentName + " | " + s.department + " | " + s.marks);
                }
            } else if (ch == 2) {
                System.out.print("Enter department: ");
                String dept = sc.nextLine();
                for (Student s : students) {
                    if (s.department.equalsIgnoreCase(dept)) {
                        System.out.println(s.studentId + " | " + s.studentName + " | " + s.department + " | " + s.marks);
                    }
                }
            } else if (ch == 3) {
                if (students.isEmpty()) {
                    System.out.println("No student records found.");
                } else {
                    Student top = students.get(0);
                    for (Student s : students) {
                        if (s.marks > top.marks) {
                            top = s;
                        }
                    }
                    System.out.println("Highest Marks: " + top.studentId + " | " + top.studentName + " | " + top.department + " | " + top.marks);
                }
            } else if (ch == 4) {
                System.out.print("Enter student name: ");
                String name = sc.nextLine();
                System.out.print("Enter department: ");
                String dept = sc.nextLine();
                System.out.print("Enter marks: ");
                double marks = sc.nextDouble();

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO students (student_name, department, marks) VALUES (?, ?, ?)"
                );
                ps.setString(1, name);
                ps.setString(2, dept);
                ps.setDouble(3, marks);
                ps.executeUpdate();

                students = loadStudents(con);
                System.out.println("Student inserted and ArrayList refreshed.");
            } else if (ch == 5) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        con.close();
        sc.close();
    }
}
