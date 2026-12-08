package model;

public class Enrollment {
    private int enrollmentId;
    private int studentId;
    private int courseId;
    private double amountPaid;
    private String enrollmentStatus;

    public Enrollment() {}

    public Enrollment(int studentId, int courseId, double amountPaid, String enrollmentStatus) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.amountPaid = amountPaid;
        this.enrollmentStatus = enrollmentStatus;
    }

    public Enrollment(int enrollmentId, int studentId, int courseId, double amountPaid, String enrollmentStatus) {
        this.enrollmentId = enrollmentId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.amountPaid = amountPaid;
        this.enrollmentStatus = enrollmentStatus;
    }

    public int getEnrollmentId() { return enrollmentId; }
    public void setEnrollmentId(int enrollmentId) { this.enrollmentId = enrollmentId; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }

    public double getAmountPaid() { return amountPaid; }
    public void setAmountPaid(double amountPaid) { this.amountPaid = amountPaid; }

    public String getEnrollmentStatus() { return enrollmentStatus; }
    public void setEnrollmentStatus(String enrollmentStatus) { this.enrollmentStatus = enrollmentStatus; }
}
