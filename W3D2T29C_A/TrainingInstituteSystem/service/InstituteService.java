package service;

import dao.CourseDAO;
import dao.EnrollmentDAO;
import dao.StudentDAO;
import model.Course;
import model.Enrollment;
import model.Student;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class InstituteService {
    private final StudentDAO studentDAO = new StudentDAO();
    private final CourseDAO courseDAO = new CourseDAO();
    private final EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

    private ArrayList<Student> studentCache = new ArrayList<>();
    private HashMap<Integer, Course> courseCache = new HashMap<>();

    public InstituteService() {
        refreshCaches();
    }

    public void refreshCaches() {
        try {
            studentCache = studentDAO.getAllStudents();
            courseCache = courseDAO.getAllCourses();
        } catch (SQLException e) {
            System.err.println("Error syncing data from database: " + e.getMessage());
        }
    }

    public void addStudent(String name, String email, String phone, String dept) {
        try {
            Student student = new Student(name, email, phone, dept);
            if (studentDAO.addStudent(student)) {
                refreshCaches();
                System.out.println("Student added successfully.");
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("Error: Email '" + email + "' already exists.");
        } catch (SQLException e) {
            System.err.println("Database Error: " + e.getMessage());
        }
    }

    public void addCourse(String courseName, double fee, int duration) {
        try {
            if (fee < 0 || duration <= 0) {
                System.err.println("Invalid fee or duration.");
                return;
            }
            Course course = new Course(courseName, fee, duration);
            if (courseDAO.addCourse(course)) {
                refreshCaches();
                System.out.println("Course added successfully.");
            }
        } catch (SQLException e) {
            System.err.println("Database Error: " + e.getMessage());
        }
    }

    public void enrollStudent(int studentId, int courseId, double amountPaid) {
        try {
            if (amountPaid < 0) {
                System.err.println("Amount paid cannot be negative.");
                return;
            }
            Enrollment enrollment = new Enrollment(studentId, courseId, amountPaid, "PENDING");
            if (enrollmentDAO.enrollStudentWithTransaction(enrollment)) {
                System.out.println("Student enrolled successfully. Status: " + enrollment.getEnrollmentStatus());
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("Error: Invalid Student ID or Course ID.");
        } catch (SQLException e) {
            System.err.println("Enrollment Failed: " + e.getMessage());
        }
    }

    public void displayAllStudents() {
        refreshCaches();
        if (studentCache.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.println("\n--- All Students ---");
        for (Student s : studentCache) {
            System.out.println(s);
        }
    }

    public void displayAllCourses() {
        refreshCaches();
        if (courseCache.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }
        System.out.println("\n--- Available Courses ---");
        for (Course c : courseCache.values()) {
            System.out.println(c);
        }
    }

    public void searchStudentById(int id) {
        try {
            Student s = studentDAO.getStudentById(id);
            if (s != null) {
                System.out.println("Student Found: " + s);
            } else {
                System.out.println("No student found with ID: " + id);
            }
        } catch (SQLException e) {
            System.err.println("Search Error: " + e.getMessage());
        }
    }

    public void updateStudent(int id, String name, String email, String phone, String dept) {
        try {
            Student existing = studentDAO.getStudentById(id);
            if (existing == null) {
                System.out.println("Student ID " + id + " not found.");
                return;
            }
            Student updated = new Student(id, name, email, phone, dept);
            if (studentDAO.updateStudent(updated)) {
                refreshCaches();
                System.out.println("Student updated successfully.");
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("Update Failed: Email '" + email + "' is already in use.");
        } catch (SQLException e) {
            System.err.println("Update Error: " + e.getMessage());
        }
    }

    public void deleteStudent(int id) {
        try {
            if (studentDAO.deleteStudent(id)) {
                refreshCaches();
                System.out.println("Student ID " + id + " deleted successfully.");
            } else {
                System.out.println("Student ID " + id + " not found.");
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("Cannot delete Student ID " + id + ": Student has active course enrollments (Foreign Key Constraint).");
        } catch (SQLException e) {
            System.err.println("Delete Error: " + e.getMessage());
        }
    }

    public void displayEnrollmentsAndPendingFees() {
        try {
            List<String> records = enrollmentDAO.getStudentEnrollmentsWithPendingFees();
            if (records.isEmpty()) {
                System.out.println("No enrollments found.");
                return;
            }
            System.out.println("\n--- Student Enrollments & Pending Fees ---");
            records.forEach(System.out::println);
        } catch (SQLException e) {
            System.err.println("Error fetching enrollment details: " + e.getMessage());
        }
    }

    public void displayTotalCollectedPerCourse() {
        try {
            List<String> totals = enrollmentDAO.getTotalAmountCollectedPerCourse();
            if (totals.isEmpty()) {
                System.out.println("No course collection records found.");
                return;
            }
            System.out.println("\n--- Total Amount Collected Per Course ---");
            totals.forEach(System.out::println);
        } catch (SQLException e) {
            System.err.println("Error calculating course totals: " + e.getMessage());
        }
    }
}
