
package SECTIOND;
import java.sql.*;
import java.util.Scanner;
class DBConnection  {
  public static Connection getConnection() throws SQLException{
    String url="jdbc:mysql://localhost:3306/college_db";
    String user="root";
    String password="..";
    return DriverManager.getConnection(url, user, password);
    }
    int student_id;
    String student_name;
    int age;
    String department;
    double marks;
  public void adddetaisl() throws SQLException{
      Connection con=DBConnection.getConnection();
      PreparedStatement ps = con.prepareStatement("INSERT INTO students values(?,?,?,?,?)");
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter ID=");
      student_id=sc.nextInt();
      ps.setInt(1,student_id);
      sc.nextLine();
      System.out.println("Enter Name=");
      student_name=sc.nextLine();
      ps.setString(2,student_name);
      System.out.println("Enter Age=");
      age=sc.nextInt();
      ps.setInt(3,age);
      sc.nextLine();
      System.out.println("Enter Departmenet=");
      department=sc.nextLine();
      ps.setString(4,department);
      System.out.println("Enter maerks=");
      marks=sc.nextDouble();
      ps.setDouble(5,marks);
      ps.executeUpdate();
      con.close();
    }
    public void displayStudents() throws SQLException{
      Connection con = DBConnection.getConnection();
      Statement s=con.createStatement();
      ResultSet rs=s.executeQuery("Select * from students");
      while(rs.next()){
        System.out.println("Student Id="+rs.getInt(1)+"\tName="+rs.getString(2)+"\tAge="+rs.getInt(3)+"\tDepartment="+rs.getString(4)+"\tMarks="+rs.getDouble(5));
      }
      con.close();
      
    }
    public void UpdateStudents() throws Exception {
      Connection con =DBConnection.getConnection();
      PreparedStatement ps1=con.prepareStatement("Update students set marks = ? where student_id=?");
      Scanner sc =new Scanner(System.in);
      System.out.println("Enter Student Id where change of marks require=");
      int num=sc.nextInt();
      System.out.println("Enter marks to be changed/updatd=");
      double marks=sc.nextDouble();
      ps1.setDouble(1, marks);
      ps1.setInt(2, num);
      ps1.executeUpdate();
      con.close();
    }
    public void deleteStudent() throws Exception{
      Connection con =DBConnection.getConnection();
      PreparedStatement ps2=con.prepareStatement("DELETE FROM students where student_id=?");
      Scanner sc =new Scanner(System.in);
      System.out.println("Enter Student Id where deletion of row require=");
      int num=sc.nextInt();
      ps2.setInt(1,num);
      ps2.executeUpdate();
      con.close();
    }
}
class Main{
  public static void main(String[] args) throws Exception {
      Scanner sc=new Scanner(System.in);
      DBConnection db=new DBConnection();
      while (true) {
            System.out.println("\n1.Add  2.View  3.Update  4.Delete  5.Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> db.adddetaisl();
                case 2 -> db.displayStudents();
                case 3 -> db.UpdateStudents();
                case 4 -> db.deleteStudent();
                case 5 -> {
                  sc.close();
                  System.exit(0);
                }
                default -> System.out.println("Invalid choice");
            }
      }
  }
}
