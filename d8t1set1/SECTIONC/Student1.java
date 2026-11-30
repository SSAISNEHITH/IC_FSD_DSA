package SECTIONC;

public class Student1 {
  int studentId=1;
  String studentName="sai";
  public void displayDetails(){
    System.out.println("Name="+studentName+"\nID="+studentId);
  }
} 
class ScholarshipStudent extends Student1{
double ScholarshipAmount=12000.23;
@Override 
public void displayDetails(){
  super.displayDetails();
    System.out.println("Scholarship Details="+ScholarshipAmount);
  }
}
class Main{
  public static void main(String [] args){
    ScholarshipStudent ss =new ScholarshipStudent();
    ss.displayDetails();
  }
}
