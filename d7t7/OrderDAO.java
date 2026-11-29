import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
public class OrderDAO {
public int insertCustomer(Customer customer) throws Exception {
String sql="INSERT INTO customers1(customer_name,email) VALUES(?,?)";
try(Connection con=DBConnection.getConnection();PreparedStatement ps=con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)) {
ps.setString(1,customer.getCustomerName());
ps.setString(2,customer.getEmail());
ps.executeUpdate();
ResultSet rs=ps.getGeneratedKeys();
if(rs.next()) {
customer.setCustomerId(rs.getInt(1));
}
}
return customer.getCustomerId();
}
public int insertProduct(Product product) throws Exception {
String sql="INSERT INTO products1(product_name,price) VALUES(?,?)";
try(Connection con=DBConnection.getConnection();PreparedStatement ps=con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)) {
ps.setString(1,product.getProductName());
ps.setDouble(2,product.getPrice());
ps.executeUpdate();
ResultSet rs=ps.getGeneratedKeys();
if(rs.next()) {
product.setProductId(rs.getInt(1));
}
}
return product.getProductId();
}
public void insertOrder(Order order) throws Exception {
String sql="INSERT INTO orders1(customer_id,product_id,quantity,total_amount) VALUES(?,?,?,?)";
try(Connection con=DBConnection.getConnection();PreparedStatement ps=con.prepareStatement(sql)) {
ps.setInt(1,order.getCustomer().getCustomerId());
ps.setInt(2,order.getProduct().getProductId());
ps.setInt(3,order.getQuantity());
ps.setDouble(4,order.getTotalAmount());
ps.executeUpdate();
System.out.println("Order inserted successfully");
}
}
public void displayOrders() throws Exception {
String sql="SELECT c.customer_name,p.product_name,o.quantity,o.total_amount FROM orders1 o JOIN customers1 c ON o.customer_id=c.customer_id JOIN products1 p ON o.product_id=p.product_id";
try(Connection con=DBConnection.getConnection();PreparedStatement ps=con.prepareStatement(sql);ResultSet rs=ps.executeQuery()) {
System.out.println("Customer Name\tProduct Name\tQuantity\tTotal Amount");
while(rs.next()) {
System.out.println(rs.getString("customer_name")+"\t"+rs.getString("product_name")+"\t"+rs.getInt("quantity")+"\t"+rs.getDouble("total_amount"));
}
}
}
}