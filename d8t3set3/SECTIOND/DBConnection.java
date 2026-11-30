
package SECTIOND;
import java.sql.*;
import java.util.Scanner;
class DBConnection{
    public static Connection getConnection() throws SQLException{
        String url="jdbc:mysql://localhost:3306/store_db";
        String user="root";
        String password="YOUR_PASSWORD";
        return DriverManager.getConnection(url,user,password);
    }
    int product_id;
    String product_name;
    String category;
    double price;
    int stock_quantity;
    public void addProduct() throws SQLException{
        Connection con=DBConnection.getConnection();
        PreparedStatement ps=con.prepareStatement("INSERT INTO products VALUES(?,?,?,?,?)");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Product ID=");
        product_id=sc.nextInt();
        ps.setInt(1,product_id);
        sc.nextLine();
        System.out.println("Enter Product Name=");
        product_name=sc.nextLine();
        ps.setString(2,product_name);
        System.out.println("Enter Category=");
        category=sc.nextLine();
        ps.setString(3,category);
        System.out.println("Enter Price=");
        price=sc.nextDouble();
        ps.setDouble(4,price);
        System.out.println("Enter Stock Quantity=");
        stock_quantity=sc.nextInt();
        ps.setInt(5,stock_quantity);
        ps.executeUpdate();
        con.close();
    }
    public void displayProducts() throws SQLException{
        Connection con=DBConnection.getConnection();
        Statement s=con.createStatement();
        ResultSet rs=s.executeQuery("Select * from products");
        while(rs.next()){
            System.out.println("Product Id="+rs.getInt(1)+"\tName="+rs.getString(2)+"\tCategory="+rs.getString(3)+"\tPrice="+rs.getDouble(4)+"\tStock Quantity="+rs.getInt(5));
        }
        con.close();
    }
    public void UpdateProduct() throws Exception{
        Connection con=DBConnection.getConnection();
        PreparedStatement ps1=con.prepareStatement("Update products set price=? where product_id=?");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Product Id where change of price required=");
        int num=sc.nextInt();
        System.out.println("Enter price to be changed/updated=");
        double price=sc.nextDouble();
        ps1.setDouble(1,price);
        ps1.setInt(2,num);
        ps1.executeUpdate();
        con.close();
    }
    public void deleteProduct() throws Exception{
        Connection con=DBConnection.getConnection();
        PreparedStatement ps2=con.prepareStatement("DELETE FROM products where product_id=?");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Product Id where deletion of row required=");
        int num=sc.nextInt();
        ps2.setInt(1,num);
        ps2.executeUpdate();
        con.close();
    }
}
class Main{
    public static void main(String[] args) throws Exception{
        Scanner sc=new Scanner(System.in);
        DBConnection db=new DBConnection();
        while(true){
            System.out.println("\n1.Add Product  2.View Products  3.Update Product  4.Delete Product  5.Exit");
            System.out.println("Choice: ");
            int ch=sc.nextInt();
            switch(ch){
                case 1 -> db.addProduct();
                case 2 -> db.displayProducts();
                case 3 -> db.UpdateProduct();
                case 4 -> db.deleteProduct();
                case 5 -> {
                    sc.close();
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}