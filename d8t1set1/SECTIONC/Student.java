package  SECTIONC;
public class Student {
  private int student_id;
  private String studentName;
  private double marks;
  Student(int student_id,String studentName,double marks){
    this.student_id=student_id;
    this.studentName=studentName;
    this.marks=marks;
  }
  public int getStudent_id() {
    return student_id;
  }
  public void setStudent_id(int student_id) {
    this.student_id = student_id;
  }
  public String getStudentName() {
    return studentName;
  }
  public void setStudentName(String studentName) {
    this.studentName = studentName;
  }
  public double getMarks() {
    return marks;
  }
  public void setMarks(double marks) {
    this.marks = marks;
  }
  public void displayDetails(){
    System.out.println("NAme="+studentName+"\nID="+student_id+"\nmarks="+marks);
  }
}
class Main{
  public static void main(String[] args) {
    Student s =new Student(1,"sai",45);
    s.displayDetails();
  }
}
