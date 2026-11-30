
package dao;
import java.sql.*;
import java.util.*;
import model.Product;
import model.StockHistory;
import util.DBConnection;
public class InventoryDAO {
    public boolean addStock(int productId,int quantity) {
        if(quantity<=0) return false;
        String update="UPDATE products SET stock_quantity=stock_quantity+? WHERE product_id=?";
        String history="INSERT INTO stock_history(product_id,change_type,quantity,change_date) VALUES(?,'STOCK_IN',?,CURRENT_DATE)";
        try(Connection con=DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try(PreparedStatement ps=con.prepareStatement(update); PreparedStatement hs=con.prepareStatement(history)) {
                ps.setInt(1,quantity);
                ps.setInt(2,productId);
                if(ps.executeUpdate()==0) throw new SQLException("Product not found");
                hs.setInt(1,productId);
                hs.setInt(2,quantity);
                hs.executeUpdate();
                con.commit();
                return true;
            } catch(SQLException e) {
                con.rollback();
                System.out.println(e.getMessage());
                return false;
            } finally {
                con.setAutoCommit(true);
            }
        } catch(SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    public boolean reduceStock(int productId,int quantity) {
        if(quantity<=0) return false;
        String sql="UPDATE products SET stock_quantity=stock_quantity-? WHERE product_id=? AND stock_quantity>=?";
        try(Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setInt(1,quantity);
            ps.setInt(2,productId);
            ps.setInt(3,quantity);
            return ps.executeUpdate()>0;
        } catch(SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    public ArrayList<Product> getAllStock() {
        ArrayList<Product> list=new ArrayList<>();
        String sql="SELECT * FROM products ORDER BY product_id";
        try(Connection con=DBConnection.getConnection(); Statement st=con.createStatement(); ResultSet rs=st.executeQuery(sql)) {
            while(rs.next()) {
                list.add(new Product(rs.getInt("product_id"),rs.getString("product_name"),rs.getString("category"),rs.getDouble("price"),rs.getInt("stock_quantity"),rs.getString("supplier")));
            }
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }
    public ArrayList<Product> getLowStock() {
        ArrayList<Product> list=new ArrayList<>();
        String sql="SELECT * FROM products WHERE stock_quantity<10 ORDER BY stock_quantity";
        try(Connection con=DBConnection.getConnection(); Statement st=con.createStatement(); ResultSet rs=st.executeQuery(sql)) {
            while(rs.next()) {
                list.add(new Product(rs.getInt("product_id"),rs.getString("product_name"),rs.getString("category"),rs.getDouble("price"),rs.getInt("stock_quantity"),rs.getString("supplier")));
            }
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }
    public ArrayList<Product> getProductsByCategory(String category) {
        ArrayList<Product> list=new ArrayList<>();
        String sql="SELECT * FROM products WHERE category=?";
        try(Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setString(1,category);
            try(ResultSet rs=ps.executeQuery()) {
                while(rs.next()) {
                    list.add(new Product(rs.getInt("product_id"),rs.getString("product_name"),rs.getString("category"),rs.getDouble("price"),rs.getInt("stock_quantity"),rs.getString("supplier")));
                }
            }
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }
    public TreeMap<Integer,Integer> getStockTreeMap() {
        TreeMap<Integer,Integer> stock=new TreeMap<>();
        String sql="SELECT product_id,stock_quantity FROM products ORDER BY product_id";
        try(Connection con=DBConnection.getConnection(); Statement st=con.createStatement(); ResultSet rs=st.executeQuery(sql)) {
            while(rs.next()) stock.put(rs.getInt("product_id"),rs.getInt("stock_quantity"));
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return stock;
    }
    public ArrayList<StockHistory> getStockHistory() {
        ArrayList<StockHistory> list=new ArrayList<>();
        String sql="SELECT * FROM stock_history ORDER BY history_id DESC";
        try(Connection con=DBConnection.getConnection(); Statement st=con.createStatement(); ResultSet rs=st.executeQuery(sql)) {
            while(rs.next()) {
                list.add(new StockHistory(rs.getInt("history_id"),rs.getInt("product_id"),rs.getString("change_type"),rs.getInt("quantity"),rs.getDate("change_date")));
            }
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }
    public ArrayList<StockHistory> getProductStockHistory(int productId) {
        ArrayList<StockHistory> list=new ArrayList<>();
        String sql="SELECT * FROM stock_history WHERE product_id=? ORDER BY history_id DESC";
        try(Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setInt(1,productId);
            try(ResultSet rs=ps.executeQuery()) {
                while(rs.next()) {
                    list.add(new StockHistory(rs.getInt("history_id"),rs.getInt("product_id"),rs.getString("change_type"),rs.getInt("quantity"),rs.getDate("change_date")));
                }
            }
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }
}
