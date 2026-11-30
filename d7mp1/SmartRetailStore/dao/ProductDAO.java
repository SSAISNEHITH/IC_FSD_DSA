
package dao;
import java.sql.*;
import java.util.*;
import model.Product;
import util.DBConnection;
public class ProductDAO {
    public ArrayList<Product> products = new ArrayList<>();
    public HashMap<Integer,Product> productMap = new HashMap<>();
    public HashSet<String> categories = new HashSet<>();
    public TreeSet<Double> prices = new TreeSet<>();
    public TreeMap<Integer,Integer> stockMap = new TreeMap<>();
    public boolean addProduct(Product p) {
        String sql = "INSERT INTO products(product_name,category,price,stock_quantity,supplier) VALUES(?,?,?,?,?)";
        try(Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setString(1,p.getProductName());
            ps.setString(2,p.getCategory());
            ps.setDouble(3,p.getPrice());
            ps.setInt(4,p.getStockQuantity());
            ps.setString(5,p.getSupplier());
            int result=ps.executeUpdate();
            loadProducts();
            return result>0;
        } catch(SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    public ArrayList<Product> getAllProducts() {
        loadProducts();
        return products;
    }
    public void loadProducts() {
        products.clear();
        productMap.clear();
        categories.clear();
        prices.clear();
        stockMap.clear();
        String sql="SELECT * FROM products";
        try(Connection con=DBConnection.getConnection(); Statement st=con.createStatement(); ResultSet rs=st.executeQuery(sql)) {
            while(rs.next()) {
                Product p=new Product(rs.getInt("product_id"),rs.getString("product_name"),rs.getString("category"),rs.getDouble("price"),rs.getInt("stock_quantity"),rs.getString("supplier"));
                products.add(p);
                productMap.put(p.getProductId(),p);
                categories.add(p.getCategory());
                prices.add(p.getPrice());
                stockMap.put(p.getProductId(),p.getStockQuantity());
            }
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public Product searchProduct(int id) {
        loadProducts();
        return productMap.get(id);
    }
    public ArrayList<Product> searchByCategory(String category) {
        ArrayList<Product> result=new ArrayList<>();
        for(Product p:getAllProducts()) {
            if(p.getCategory().equalsIgnoreCase(category)) result.add(p);
        }
        return result;
    }
    public boolean updatePrice(int id,double price) {
        if(price<=0) return false;
        String sql="UPDATE products SET price=? WHERE product_id=?";
        try(Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setDouble(1,price);
            ps.setInt(2,id);
            boolean result=ps.executeUpdate()>0;
            loadProducts();
            return result;
        } catch(SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    public boolean updateStock(int id,int quantity) {
        if(quantity<0) return false;
        String sql="UPDATE products SET stock_quantity=? WHERE product_id=?";
        try(Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setInt(1,quantity);
            ps.setInt(2,id);
            boolean result=ps.executeUpdate()>0;
            loadProducts();
            return result;
        } catch(SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    public boolean deleteProduct(int id) {
        String sql="DELETE FROM products WHERE product_id=? AND NOT EXISTS(SELECT 1 FROM sale_items WHERE product_id=?)";
        try(Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setInt(1,id);
            ps.setInt(2,id);
            boolean result=ps.executeUpdate()>0;
            loadProducts();
            return result;
        } catch(SQLException e) {
            System.out.println("Cannot delete product: "+e.getMessage());
            return false;
        }
    }
    public ArrayList<Product> getLowStockProducts() {
        ArrayList<Product> result=new ArrayList<>();
        for(Product p:getAllProducts()) {
            if(p.getStockQuantity()<10) result.add(p);
        }
        return result;
    }
    public HashSet<String> getCategories() {
        loadProducts();
        return categories;
    }
    public TreeSet<Double> getPrices() {
        loadProducts();
        return prices;
    }
    public TreeMap<Integer,Integer> getStockMap() {
        loadProducts();
        return stockMap;
    }
}
