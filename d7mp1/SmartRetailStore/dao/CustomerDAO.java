
package dao;
import java.sql.*;
import java.util.*;
import model.Customer;
import util.DBConnection;
public class CustomerDAO {
    public boolean addCustomer(Customer c) {
        String sql="INSERT INTO customers(customer_name,phone,email,city) VALUES(?,?,?,?)";
        try(Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setString(1,c.getCustomerName());
            ps.setString(2,c.getPhone());
            ps.setString(3,c.getEmail());
            ps.setString(4,c.getCity());
            return ps.executeUpdate()>0;
        } catch(SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    public ArrayList<Customer> getAllCustomers() {
        ArrayList<Customer> list=new ArrayList<>();
        String sql="SELECT * FROM customers";
        try(Connection con=DBConnection.getConnection(); Statement st=con.createStatement(); ResultSet rs=st.executeQuery(sql)) {
            while(rs.next()) {
                list.add(new Customer(rs.getInt("customer_id"),rs.getString("customer_name"),rs.getString("phone"),rs.getString("email"),rs.getString("city")));
            }
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }
    public Customer searchCustomer(int id) {
        String sql="SELECT * FROM customers WHERE customer_id=?";
        try(Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setInt(1,id);
            try(ResultSet rs=ps.executeQuery()) {
                if(rs.next()) return new Customer(rs.getInt("customer_id"),rs.getString("customer_name"),rs.getString("phone"),rs.getString("email"),rs.getString("city"));
            }
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
    public Customer searchByPhone(String phone) {
        String sql="SELECT * FROM customers WHERE phone=?";
        try(Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setString(1,phone);
            try(ResultSet rs=ps.executeQuery()) {
                if(rs.next()) return new Customer(rs.getInt("customer_id"),rs.getString("customer_name"),rs.getString("phone"),rs.getString("email"),rs.getString("city"));
            }
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
    public boolean updateCustomer(Customer c) {
        String sql="UPDATE customers SET customer_name=?,phone=?,email=?,city=? WHERE customer_id=?";
        try(Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setString(1,c.getCustomerName());
            ps.setString(2,c.getPhone());
            ps.setString(3,c.getEmail());
            ps.setString(4,c.getCity());
            ps.setInt(5,c.getCustomerId());
            return ps.executeUpdate()>0;
        } catch(SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    public boolean deleteCustomer(int id) {
        String sql="DELETE FROM customers WHERE customer_id=? AND NOT EXISTS(SELECT 1 FROM sales WHERE customer_id=?)";
        try(Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setInt(1,id);
            ps.setInt(2,id);
            return ps.executeUpdate()>0;
        } catch(SQLException e) {
            System.out.println("Cannot delete customer: "+e.getMessage());
            return false;
        }
    }
    public ArrayList<Customer> getCustomersByCity(String city) {
        ArrayList<Customer> result=new ArrayList<>();
        String sql="SELECT * FROM customers WHERE city=?";
        try(Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setString(1,city);
            try(ResultSet rs=ps.executeQuery()) {
                while(rs.next()) result.add(new Customer(rs.getInt("customer_id"),rs.getString("customer_name"),rs.getString("phone"),rs.getString("email"),rs.getString("city")));
            }
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return result;
    }
    public int getCustomerCount() {
        String sql="SELECT COUNT(*) FROM customers";
        try(Connection con=DBConnection.getConnection(); Statement st=con.createStatement(); ResultSet rs=st.executeQuery(sql)) {
            if(rs.next()) return rs.getInt(1);
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return 0;
    }
}
