package model;

public class Course {
    private int courseId;
    private String courseName;
    private double courseFee;
    private int duration;

    public Course() {}

    public Course(String courseName, double courseFee, int duration) {
        this.courseName = courseName;
        this.courseFee = courseFee;
        this.duration = duration;
    }

    public Course(int courseId, String courseName, double courseFee, int duration) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseFee = courseFee;
        this.duration = duration;
    }

    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public double getCourseFee() { return courseFee; }
    public void setCourseFee(double courseFee) { this.courseFee = courseFee; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    @Override
    public String toString() {
        return String.format("ID: %-4d | Course: %-22s | Fee: ₹%-10.2f | Duration: %d months",
                courseId, courseName, courseFee, duration);
    }
}
