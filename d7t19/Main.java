import java.util.LinkedHashMap;
import java.util.LinkedList;
public class Main {
    public static void main(String[] args) {
        OrderDAO dao = new OrderDAO();
        LinkedHashMap<Integer, Order> orders = dao.getAllOrders();
        LinkedList<Order> pendingOrders = new LinkedList<>();
        System.out.println("ALL ORDERS");
        for (Order order : orders.values()) {
            System.out.println(order);
            if (order.getOrderStatus().equalsIgnoreCase("Pending")) {
                pendingOrders.add(order);
            }
        }
        System.out.println("\nPENDING ORDERS");
        for (Order order : pendingOrders) {
            System.out.println(order);
        }
        if (!pendingOrders.isEmpty()) {
            Order order = pendingOrders.removeFirst();
            System.out.println("\nPROCESSING FIRST PENDING ORDER");
            if (dao.updateOrderStatus(order.getOrderId(), "Processed")) {
                order.setOrderStatus("Processed");
                System.out.println("Order processed successfully!");
                System.out.println(order);
            } else {
                pendingOrders.addFirst(order);
                System.out.println("Order processing failed!");
            }
        } else {
            System.out.println("\nNo pending orders available.");
        }
        System.out.println("\nREMAINING PENDING ORDERS");
        for (Order order : pendingOrders) {
            System.out.println(order);
        }
    }
}
