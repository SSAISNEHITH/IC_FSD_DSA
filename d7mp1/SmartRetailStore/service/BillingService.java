
package service;
import dao.CustomerDAO;
import dao.ProductDAO;
import dao.SalesDAO;
import java.sql.*;
import model.CartItem;
import model.Product;
import payment.*;
import util.DBConnection;
public class BillingService {
    private SalesDAO salesDAO=new SalesDAO();
    private ProductDAO productDAO=new ProductDAO();
    private CustomerDAO customerDAO=new CustomerDAO();
    public boolean checkout(CartService cart,String paymentMode) {
        if(!cart.hasCustomer()) {
            System.out.println("Please Select A Customer First");
            return false;
        }
        if(cart.isEmpty()) {
            System.out.println("Shopping Cart Is Empty");
            return false;
        }
        if(customerDAO.searchCustomer(cart.getCustomerId())==null) {
            System.out.println("Customer Not Found");
            return false;
        }
        paymentMode=paymentMode.toUpperCase();
        Payment payment;
        if(paymentMode.equals("CASH")) payment=new CashPayment();
        else if(paymentMode.equals("UPI")) payment=new UpiPayment();
        else if(paymentMode.equals("CARD")) payment=new CardPayment();
        else {
            System.out.println("Invalid Payment Mode");
            return false;
        }
        double total=cart.calculateTotal();
        int saleId=0;
        try(Connection con=DBConnection.getConnection()) {
            if(con==null) throw new SQLException("Database Connection Failed");
            con.setAutoCommit(false);
            try {
                for(CartItem item:cart.getCartItems()) {
                    Product current=productDAO.searchProduct(item.getProduct().getProductId());
                    if(current==null || item.getQuantity()>current.getStockQuantity()) {
                        throw new SQLException("Insufficient stock for "+item.getProduct().getProductName());
                    }
                }
                saleId=salesDAO.insertSale(con,cart.getCustomerId(),total,paymentMode);
                for(CartItem item:cart.getCartItems()) {
                    int productId=item.getProduct().getProductId();
                    int quantity=item.getQuantity();
                    double price=item.getProduct().getPrice();
                    salesDAO.insertSaleItem(con,saleId,productId,quantity,price);
                    salesDAO.updateProductStock(con,productId,quantity);
                    salesDAO.insertStockHistory(con,productId,quantity);
                }
                con.commit();
            } catch(Exception e) {
                con.rollback();
                System.out.println("Checkout Failed: "+e.getMessage());
                return false;
            } finally {
                con.setAutoCommit(true);
            }
        } catch(SQLException e) {
            System.out.println("Database Error: "+e.getMessage());
            return false;
        }
        productDAO.loadProducts();
        payment.processPayment(total);
        System.out.println("\n========== PURCHASE RECEIPT ==========");
        System.out.println("Sale ID: "+saleId);
        System.out.println("Customer ID: "+cart.getCustomerId());
        System.out.println("Payment Mode: "+paymentMode);
        System.out.println("---------------------------------------");
        System.out.println("PRODUCT\tQUANTITY\tPRICE\tSUBTOTAL");
        for(CartItem item:cart.getCartItems()) {
            System.out.println(item.getProduct().getProductName()+"\t"+item.getQuantity()+"\t"+item.getProduct().getPrice()+"\t"+item.getSubtotal());
        }
        System.out.println("---------------------------------------");
        System.out.println("TOTAL AMOUNT: Rs."+total);
        System.out.println("Payment Status: SUCCESS");
        System.out.println("=======================================");
        cart.clearCart();
        return true;
    }
}
