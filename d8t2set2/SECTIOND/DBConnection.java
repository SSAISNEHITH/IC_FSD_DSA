
package SECTIOND;
import java.sql.*;
import java.util.Scanner;
class DBConnection  {
  public static Connection getConnection() throws SQLException{
    String url="jdbc:mysql://localhost:3306/company_db";
    String user="root";
    String password="24HR1A05F0@saisnehithbackbencher";
    return DriverManager.getConnection(url, user, password);
    }
    int employee_id;
    String employee_name;
    String designation;
    String department;
    double salary;
  public void addEmployee() throws SQLException{
      Connection con=DBConnection.getConnection();
      PreparedStatement ps = con.prepareStatement("INSERT INTO employees values(?,?,?,?,?)");
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter Employee ID=");
      employee_id=sc.nextInt();
      ps.setInt(1,employee_id);
      sc.nextLine();
      System.out.println("Enter Employee Name=");
      employee_name=sc.nextLine();
      ps.setString(2,employee_name);
      System.out.println("Enter Designation=");
      designation=sc.nextLine();
      ps.setString(3,designation);
      System.out.println("Enter Department=");
      department=sc.nextLine();
      ps.setString(4,department);
      System.out.println("Enter Salary=");
      salary=sc.nextDouble();
      ps.setDouble(5,salary);
      ps.executeUpdate();
      con.close();
    }
    public void displayEmployees() throws SQLException{
      Connection con = DBConnection.getConnection();
      Statement s=con.createStatement();
      ResultSet rs=s.executeQuery("Select * from employees");
      while(rs.next()){
        System.out.println("Employee Id="+rs.getInt(1)+"\tName="+rs.getString(2)+"\tDesignation="+rs.getString(3)+"\tDepartment="+rs.getString(4)+"\tSalary="+rs.getDouble(5));
      }
      con.close();
      
    }
    public void UpdateEmployee() throws Exception {
      Connection con =DBConnection.getConnection();
      PreparedStatement ps1=con.prepareStatement("Update employees set salary = ? where employee_id=?");
      Scanner sc =new Scanner(System.in);
      System.out.println("Enter Employee Id where change of salary required=");
      int num=sc.nextInt();
      System.out.println("Enter salary to be changed/updated=");
      double salary=sc.nextDouble();
      ps1.setDouble(1, salary);
      ps1.setInt(2, num);
      ps1.executeUpdate();
      con.close();
    }
    public void deleteEmployee() throws Exception{
      Connection con =DBConnection.getConnection();
      PreparedStatement ps2=con.prepareStatement("DELETE FROM employees where employee_id=?");
      Scanner sc =new Scanner(System.in);
      System.out.println("Enter Employee Id where deletion of row required=");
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
            System.out.println("\n1.Add Employee  2.View Employees  3.Update Employee  4.Delete Employee  5.Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> db.addEmployee();
                case 2 -> db.displayEmployees();
                case 3 -> db.UpdateEmployee();
                case 4 -> db.deleteEmployee();
                case 5 -> {
                  sc.close();
                  System.exit(0);
                }
                default -> System.out.println("Invalid choice");
            }
      }
  }
}
