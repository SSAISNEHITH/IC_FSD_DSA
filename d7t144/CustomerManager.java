import java.sql.*;
import java.util.*;

public class CustomerManager {

    TreeMap<Integer, Customer> customers =
            new TreeMap<>();

    // Load Customers
    public void loadCustomers() {

        String sql = "SELECT * FROM customers";

        try (Connection con =
                     DBConnection.getConnection();
             Statement st =
                     con.createStatement();
             ResultSet rs =
                     st.executeQuery(sql)) {

            while (rs.next()) {

                Customer c =
                        new Customer(
                                rs.getInt("customer_id"),
                                rs.getString("customer_name"),
                                rs.getString("phone_number"),
                                rs.getString("city"));

                customers.put(
                        c.getCustomerId(), c);
            }

            System.out.println(
                    "Customers Loaded");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Display using entrySet()
    public void displayCustomers() {

        System.out.println(
                "\nCustomer Records");

        for (Map.Entry<Integer, Customer> entry
                : customers.entrySet()) {

            Customer c =
                    entry.getValue();

            System.out.println(
                    entry.getKey() + " "
                    + c.getCustomerName() + " "
                    + c.getPhoneNumber() + " "
                    + c.getCity());
        }
    }

    // Search using customer ID
    public void searchCustomer(int id) {

        Customer c = customers.get(id);

        if (c != null) {

            System.out.println(
                    "\nCustomer Found");

            System.out.println(
                    c.getCustomerId() + " "
                    + c.getCustomerName() + " "
                    + c.getPhoneNumber() + " "
                    + c.getCity());
        } else {

            System.out.println(
                    "Customer Not Found");
        }
    }

    // First and Last Customer
    public void firstAndLastCustomer() {

        System.out.println(
                "\nFirst Customer ID : "
                        + customers.firstKey());

        System.out.println(
                "Last Customer ID : "
                        + customers.lastKey());
    }

    // Update Phone Number
    public void updatePhoneNumber(
            int id,
            String phone) {

        String sql =
        "UPDATE customers SET phone_number=? WHERE customer_id=?";

        try (Connection con =
                     DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setString(1, phone);
            ps.setInt(2, id);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                Customer c =
                        customers.get(id);

                if (c != null) {

                    c.setPhoneNumber(phone);
                }

                System.out.println(
                        "Phone Number Updated");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Total Customers
    public void totalCustomers() {

        System.out.println(
                "\nTotal Customers : "
                        + customers.size());
    }
}