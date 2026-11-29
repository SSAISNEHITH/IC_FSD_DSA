import java.sql.*;
import java.util.Scanner;

class app {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/d6t1";
        String user = "root";
        String password = "24HR1A05F0@saisnehithbackbencher";
        String query = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";

        try (
            Connection con = DriverManager.getConnection(url, user, password);
            PreparedStatement pstmt = con.prepareStatement(query);
            Scanner sc = new Scanner(System.in)
        ) {
            System.out.println("Connection established");

            System.out.print("Enter ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            pstmt.setInt(1, id);
            pstmt.setString(2, name);
            pstmt.setInt(3, age);
            pstmt.setString(4, department);
            pstmt.setString(5, email);

            int rows = pstmt.executeUpdate();
            System.out.println(rows + " row(s) inserted successfully.");

        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
            
        }
    }
}