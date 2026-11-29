public class Main {
public static void main(String[] args) {
try {
OrderDAO dao=new OrderDAO();
Customer customer=new Customer("Sai","sai@gmail.com");
Product product=new Product("Laptop",55000);
dao.insertCustomer(customer);
dao.insertProduct(product);
Order order=new Order(customer,product,2);
dao.insertOrder(order);
System.out.println("\nOrder Details:");
dao.displayOrders();
}
catch(Exception e) {
System.out.println(e.getMessage());
}
}
}