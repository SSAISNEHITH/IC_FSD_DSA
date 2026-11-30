
package dao;
import java.sql.*;
import java.util.*;
import model.Sale;
import model.SaleItem;
import util.DBConnection;
public class SalesDAO {
    public LinkedHashMap<Integer,Sale> salesMap=new LinkedHashMap<>();
    public int insertSale(Connection con,int customerId,double total,String paymentMode) throws SQLException {
        String sql="INSERT INTO sales(customer_id,sale_date,total_amount,payment_mode) VALUES(?,CURRENT_DATE,?,?)";
        try(PreparedStatement ps=con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1,customerId);
            ps.setDouble(2,total);
            ps.setString(3,paymentMode);
            ps.executeUpdate();
            try(ResultSet rs=ps.getGeneratedKeys()) {
                if(rs.next()) return rs.getInt(1);
            }
        }
        throw new SQLException("Sale ID generation failed");
    }
    public void insertSaleItem(Connection con,int saleId,int productId,int quantity,double price) throws SQLException {
        String sql="INSERT INTO sale_items(sale_id,product_id,quantity,price,subtotal) VALUES(?,?,?,?,?)";
        try(PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setInt(1,saleId);
            ps.setInt(2,productId);
            ps.setInt(3,quantity);
            ps.setDouble(4,price);
            ps.setDouble(5,quantity*price);
            ps.executeUpdate();
        }
    }
    public void updateProductStock(Connection con,int productId,int quantity) throws SQLException {
        String sql="UPDATE products SET stock_quantity=stock_quantity-? WHERE product_id=? AND stock_quantity>=?";
        try(PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setInt(1,quantity);
            ps.setInt(2,productId);
            ps.setInt(3,quantity);
            if(ps.executeUpdate()==0) throw new SQLException("Insufficient stock for product ID: "+productId);
        }
    }
    public void insertStockHistory(Connection con,int productId,int quantity) throws SQLException {
        String sql="INSERT INTO stock_history(product_id,change_type,quantity,change_date) VALUES(?,'SALE',?,CURRENT_DATE)";
        try(PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setInt(1,productId);
            ps.setInt(2,quantity);
            ps.executeUpdate();
        }
    }
    public ArrayList<Sale> getAllSales() {
        ArrayList<Sale> list=new ArrayList<>();
        salesMap.clear();
        String sql="SELECT * FROM sales ORDER BY sale_id";
        try(Connection con=DBConnection.getConnection(); Statement st=con.createStatement(); ResultSet rs=st.executeQuery(sql)) {
            while(rs.next()) {
                Sale s=new Sale(rs.getInt("sale_id"),rs.getInt("customer_id"),rs.getDate("sale_date"),rs.getDouble("total_amount"),rs.getString("payment_mode"));
                list.add(s);
                salesMap.put(s.getSaleId(),s);
            }
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }
    public Sale searchSale(int id) {
        getAllSales();
        return salesMap.get(id);
    }
    public ArrayList<Sale> getCustomerSales(int customerId) {
        ArrayList<Sale> list=new ArrayList<>();
        String sql="SELECT * FROM sales WHERE customer_id=? ORDER BY sale_date DESC,sale_id DESC";
        try(Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setInt(1,customerId);
            try(ResultSet rs=ps.executeQuery()) {
                while(rs.next()) list.add(new Sale(rs.getInt("sale_id"),rs.getInt("customer_id"),rs.getDate("sale_date"),rs.getDouble("total_amount"),rs.getString("payment_mode")));
            }
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }
    public ArrayList<SaleItem> getSaleItems(int saleId) {
        ArrayList<SaleItem> list=new ArrayList<>();
        String sql="SELECT * FROM sale_items WHERE sale_id=?";
        try(Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setInt(1,saleId);
            try(ResultSet rs=ps.executeQuery()) {
                while(rs.next()) list.add(new SaleItem(rs.getInt("sale_item_id"),rs.getInt("sale_id"),rs.getInt("product_id"),rs.getInt("quantity"),rs.getDouble("price"),rs.getDouble("subtotal")));
            }
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }
    public ArrayList<Sale> getSalesByPaymentMode(String mode) {
        ArrayList<Sale> list=new ArrayList<>();
        String sql="SELECT * FROM sales WHERE payment_mode=?";
        try(Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setString(1,mode);
            try(ResultSet rs=ps.executeQuery()) {
                while(rs.next()) list.add(new Sale(rs.getInt("sale_id"),rs.getInt("customer_id"),rs.getDate("sale_date"),rs.getDouble("total_amount"),rs.getString("payment_mode")));
            }
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }
    public double getTotalRevenue() {
        String sql="SELECT COALESCE(SUM(total_amount),0) FROM sales";
        try(Connection con=DBConnection.getConnection(); Statement st=con.createStatement(); ResultSet rs=st.executeQuery(sql)) {
            if(rs.next()) return rs.getDouble(1);
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return 0;
    }
    public double getAverageSale() {
        String sql="SELECT COALESCE(AVG(total_amount),0) FROM sales";
        try(Connection con=DBConnection.getConnection(); Statement st=con.createStatement(); ResultSet rs=st.executeQuery(sql)) {
            if(rs.next()) return rs.getDouble(1);
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return 0;
    }
    public Sale getHighestSale() {
        String sql="SELECT * FROM sales ORDER BY total_amount DESC LIMIT 1";
        try(Connection con=DBConnection.getConnection(); Statement st=con.createStatement(); ResultSet rs=st.executeQuery(sql)) {
            if(rs.next()) return new Sale(rs.getInt("sale_id"),rs.getInt("customer_id"),rs.getDate("sale_date"),rs.getDouble("total_amount"),rs.getString("payment_mode"));
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
    public int getSaleCount() {
        String sql="SELECT COUNT(*) FROM sales";
        try(Connection con=DBConnection.getConnection(); Statement st=con.createStatement(); ResultSet rs=st.executeQuery(sql)) {
            if(rs.next()) return rs.getInt(1);
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return 0;
    }
    public LinkedHashMap<Integer,Sale> getRecentSales(int limit) {
        LinkedHashMap<Integer,Sale> result=new LinkedHashMap<>();
        String sql="SELECT * FROM sales ORDER BY sale_id DESC LIMIT ?";
        try(Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setInt(1,limit);
            try(ResultSet rs=ps.executeQuery()) {
                while(rs.next()) {
                    Sale s=new Sale(rs.getInt("sale_id"),rs.getInt("customer_id"),rs.getDate("sale_date"),rs.getDouble("total_amount"),rs.getString("payment_mode"));
                    result.put(s.getSaleId(),s);
                }
            }
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return result;
    }
    public HashMap<Integer,Integer> getProductSales() {
        HashMap<Integer,Integer> result=new HashMap<>();
        String sql="SELECT product_id,SUM(quantity) AS total_sold FROM sale_items GROUP BY product_id";
        try(Connection con=DBConnection.getConnection(); Statement st=con.createStatement(); ResultSet rs=st.executeQuery(sql)) {
            while(rs.next()) result.put(rs.getInt("product_id"),rs.getInt("total_sold"));
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return result;
    }
}
