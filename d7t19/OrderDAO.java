import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
public class OrderDAO {
    public LinkedHashMap<Integer, Order> getAllOrders() {
        LinkedHashMap<Integer, Order> orders = new LinkedHashMap<>();
        String sql = "SELECT * FROM orders2 ORDER BY order_id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Order order = new Order(
                    rs.getInt("order_id"),
                    rs.getString("customer_name"),
                    rs.getString("product_name"),
                    rs.getDouble("total_amount"),
                    rs.getString("order_status")
                );
                orders.put(order.getOrderId(), order);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }
    public boolean updateOrderStatus(int orderId, String status) {
        String sql = "UPDATE orders2 SET order_status = ? WHERE order_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, orderId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}