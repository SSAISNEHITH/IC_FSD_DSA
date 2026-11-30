
import dao.*;
import java.sql.*;
import java.util.*;
import model.*;
import service.*;
import util.DBConnection;
public class Main {
    static Scanner sc=new Scanner(System.in);
    static ProductService productService=new ProductService(sc);
    static CustomerService customerService=new CustomerService(sc);
    static CartService cartService=new CartService();
    static BillingService billingService=new BillingService();
    static ReportService reportService=new ReportService();
    static InventoryDAO inventoryDAO=new InventoryDAO();
    static SalesDAO salesDAO=new SalesDAO();
    static CustomerDAO customerDAO=new CustomerDAO();
    public static void main(String[] args) {
        if(!testConnection()) {
            System.out.println("Unable to connect to database. Check DBConnection.java");
            return;
        }
        User user=new Admin(1,"Store Administrator");
        user.displayRole();
        int choice;
        do {
            System.out.println("\n==============================================");
            System.out.println("       SMART RETAIL STORE MANAGEMENT SYSTEM");
            System.out.println("==============================================");
            System.out.println("1. Product Management");
            System.out.println("2. Customer Management");
            System.out.println("3. Shopping Cart");
            System.out.println("4. Generate Bill");
            System.out.println("5. Inventory Management");
            System.out.println("6. Sales History");
            System.out.println("7. Business Reports");
            System.out.println("8. Exit");
            choice=readInt("Enter Your Choice: ");
            switch(choice) {
                case 1: productMenu(); break;
                case 2: customerMenu(); break;
                case 3: cartMenu(); break;
                case 4: generateBill(); break;
                case 5: inventoryMenu(); break;
                case 6: salesMenu(); break;
                case 7: reportMenu(); break;
                case 8: System.out.println("Thank You For Using Smart Retail Store"); break;
                default: System.out.println("Invalid Choice");
            }
        } while(choice!=8);
        sc.close();
    }
    static boolean testConnection() {
        try(Connection con=DBConnection.getConnection()) {
            return con!=null && con.isValid(2);
        } catch(SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    static int readInt(String message) {
        while(true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine().trim());
            } catch(NumberFormatException e) {
                System.out.println("Enter a valid number");
            }
        }
    }
    static double readDouble(String message) {
        while(true) {
            try {
                System.out.print(message);
                return Double.parseDouble(sc.nextLine().trim());
            } catch(NumberFormatException e) {
                System.out.println("Enter a valid amount");
            }
        }
    }
    static String readText(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }
    static void productMenu() {
        int choice;
        do {
            System.out.println("\n========== PRODUCT MANAGEMENT ==========");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Display Products by Category");
            System.out.println("7. Display Low Stock Products");
            System.out.println("8. Display Unique Categories");
            System.out.println("9. Display Sorted Prices");
            System.out.println("10. Back to Main Menu");
            choice=readInt("Enter Choice: ");
            switch(choice) {
                case 1: productService.addProduct(); break;
                case 2: productService.viewProducts(); break;
                case 3: productService.searchProduct(readInt("Enter Product ID: ")); break;
                case 4: productService.updateProduct(readInt("Enter Product ID: ")); break;
                case 5: productService.deleteProduct(readInt("Enter Product ID: ")); break;
                case 6: productService.displayByCategory(); break;
                case 7: productService.displayLowStock(); break;
                case 8: productService.displayCategories(); break;
                case 9: productService.displaySortedPrices(); break;
                case 10: break;
                default: System.out.println("Invalid Choice");
            }
        } while(choice!=10);
    }
    static void customerMenu() {
        int choice;
        do {
            System.out.println("\n========== CUSTOMER MANAGEMENT ==========");
            System.out.println("1. Register Customer");
            System.out.println("2. View All Customers");
            System.out.println("3. Search Customer by ID");
            System.out.println("4. Search Customer by Phone");
            System.out.println("5. Update Customer");
            System.out.println("6. Delete Customer");
            System.out.println("7. Display Customers by City");
            System.out.println("8. Total Customer Count");
            System.out.println("9. Back to Main Menu");
            choice=readInt("Enter Choice: ");
            switch(choice) {
                case 1: customerService.addCustomer(); break;
                case 2: customerService.viewCustomers(); break;
                case 3: customerService.searchCustomer(readInt("Enter Customer ID: ")); break;
                case 4: customerService.searchByPhone(); break;
                case 5: customerService.updateCustomer(readInt("Enter Customer ID: ")); break;
                case 6: customerService.deleteCustomer(readInt("Enter Customer ID: ")); break;
                case 7: customerService.displayByCity(); break;
                case 8: customerService.displayCount(); break;
                case 9: break;
                default: System.out.println("Invalid Choice");
            }
        } while(choice!=9);
    }
    static void cartMenu() {
        int choice;
        do {
            System.out.println("\n========== SHOPPING CART ==========");
            System.out.println("1. Select Customer");
            System.out.println("2. View Products");
            System.out.println("3. Add Product to Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Update Cart Quantity");
            System.out.println("6. Remove Cart Item");
            System.out.println("7. Calculate Total");
            System.out.println("8. Checkout");
            System.out.println("9. Recently Viewed Products");
            System.out.println("10. Back to Main Menu");
            choice=readInt("Enter Choice: ");
            switch(choice) {
                case 1: selectCustomer(); break;
                case 2: cartService.viewProducts(); break;
                case 3:
                    int productId=readInt("Enter Product ID: ");
                    int quantity=readInt("Enter Quantity: ");
                    cartService.addToCart(productId,quantity);
                    break;
                case 4: cartService.viewCart(); break;
                case 5:
                    cartService.updateQuantity(readInt("Enter Product ID: "),readInt("Enter New Quantity: "));
                    break;
                case 6: cartService.removeFromCart(readInt("Enter Product ID: ")); break;
                case 7: System.out.println("Total: Rs."+cartService.calculateTotal()); break;
                case 8: generateBill(); break;
                case 9: System.out.println("Recently Viewed Product IDs: "+cartService.getRecentlyViewed()); break;
                case 10: break;
                default: System.out.println("Invalid Choice");
            }
        } while(choice!=10);
    }
    static void selectCustomer() {
        customerService.viewCustomers();
        int id=readInt("Enter Customer ID: ");
        Customer c=customerDAO.searchCustomer(id);
        if(c!=null) {
            cartService.setCustomerId(id);
            System.out.println("Selected Customer: "+c.getCustomerName());
        } else {
            System.out.println("Customer Not Found");
        }
    }
    static void generateBill() {
        if(!cartService.hasCustomer()) {
            System.out.println("Please select a customer from Shopping Cart first");
            return;
        }
        if(cartService.isEmpty()) {
            System.out.println("Cart Is Empty");
            return;
        }
        cartService.viewCart();
        String confirm=readText("Proceed to Checkout? (Y/N): ");
        if(!confirm.equalsIgnoreCase("Y")) return;
        System.out.println("1. Cash");
        System.out.println("2. UPI");
        System.out.println("3. Card");
        int mode=readInt("Select Payment Mode: ");
        String paymentMode;
        switch(mode) {
            case 1: paymentMode="CASH"; break;
            case 2: paymentMode="UPI"; break;
            case 3: paymentMode="CARD"; break;
            default:
                System.out.println("Invalid Payment Mode");
                return;
        }
        billingService.checkout(cartService,paymentMode);
    }
    static void inventoryMenu() {
        int choice;
        do {
            System.out.println("\n========== INVENTORY MANAGEMENT ==========");
            System.out.println("1. View All Stock");
            System.out.println("2. Add New Stock");
            System.out.println("3. Display Low Stock");
            System.out.println("4. Search Stock by Category");
            System.out.println("5. Display Stock TreeMap");
            System.out.println("6. Display Stock History");
            System.out.println("7. Back to Main Menu");
            choice=readInt("Enter Choice: ");
            switch(choice) {
                case 1: reportService.totalInventoryReport(); break;
                case 2:
                    int id=readInt("Enter Product ID: ");
                    int qty=readInt("Enter Quantity to Add: ");
                    if(inventoryDAO.addStock(id,qty)) {
                        System.out.println("Stock Added Successfully");
                    } else {
                        System.out.println("Stock Addition Failed");
                    }
                    break;
                case 3: reportService.lowStockReport(); break;
                case 4:
                    String category=readText("Enter Category: ");
                    for(Product p:inventoryDAO.getProductsByCategory(category)) {
                        System.out.println(p.getProductId()+" | "+p.getProductName()+" | Stock: "+p.getStockQuantity());
                    }
                    break;
                case 5: reportService.stockMapReport(); break;
                case 6: reportService.stockHistoryReport(); break;
                case 7: break;
                default: System.out.println("Invalid Choice");
            }
        } while(choice!=7);
    }
    static void salesMenu() {
        int choice;
        do {
            System.out.println("\n========== SALES HISTORY ==========");
            System.out.println("1. Display All Sales");
            System.out.println("2. Search Sale by ID");
            System.out.println("3. Customer Purchase History");
            System.out.println("4. Display Products in a Sale");
            System.out.println("5. Sales by Payment Mode");
            System.out.println("6. Total Revenue");
            System.out.println("7. Average Sale Amount");
            System.out.println("8. Highest Value Sale");
            System.out.println("9. Number of Transactions");
            System.out.println("10. Recent Sales");
            System.out.println("11. Back to Main Menu");
            choice=readInt("Enter Choice: ");
            switch(choice) {
                case 1:
                    for(Sale s:salesDAO.getAllSales()) displaySale(s);
                    break;
                case 2:
                    Sale sale=salesDAO.searchSale(readInt("Enter Sale ID: "));
                    if(sale==null) System.out.println("Sale Not Found");
                    else displaySale(sale);
                    break;
                case 3:
                    int customerId=readInt("Enter Customer ID: ");
                    ArrayList<Sale> history=salesDAO.getCustomerSales(customerId);
                    for(Sale s:history) displaySale(s);
                    if(history.isEmpty()) System.out.println("No Purchase History");
                    break;
                case 4:
                    int saleId=readInt("Enter Sale ID: ");
                    ArrayList<SaleItem> items=salesDAO.getSaleItems(saleId);
                    for(SaleItem item:items) {
                        System.out.println("Product ID: "+item.getProductId()+" | Quantity: "+item.getQuantity()+" | Price: "+item.getPrice()+" | Subtotal: "+item.getSubtotal());
                    }
                    if(items.isEmpty()) System.out.println("No Items Found");
                    break;
                case 5:
                    String mode=readText("Enter CASH, UPI or CARD: ").toUpperCase();
                    for(Sale s:salesDAO.getSalesByPaymentMode(mode)) displaySale(s);
                    break;
                case 6: System.out.println("Total Revenue: Rs."+salesDAO.getTotalRevenue()); break;
                case 7: System.out.println("Average Sale: Rs."+salesDAO.getAverageSale()); break;
                case 8:
                    Sale highest=salesDAO.getHighestSale();
                    if(highest==null) System.out.println("No Sales Available");
                    else displaySale(highest);
                    break;
                case 9: System.out.println("Total Transactions: "+salesDAO.getSaleCount()); break;
                case 10:
                    for(Sale s:salesDAO.getRecentSales(10).values()) displaySale(s);
                    break;
                case 11: break;
                default: System.out.println("Invalid Choice");
            }
        } while(choice!=11);
    }
    static void displaySale(Sale s) {
        System.out.println("Sale ID: "+s.getSaleId()+" | Customer ID: "+s.getCustomerId()+" | Date: "+s.getSaleDate()+" | Amount: Rs."+s.getTotalAmount()+" | Payment: "+s.getPaymentMode());
    }
    static void reportMenu() {
        int choice;
        do {
            System.out.println("\n========== BUSINESS REPORTS ==========");
            System.out.println("1. Total Inventory Report");
            System.out.println("2. Low Stock Report");
            System.out.println("3. Category Report");
            System.out.println("4. Revenue Report");
            System.out.println("5. Product Sales Report");
            System.out.println("6. Payment Report");
            System.out.println("7. Best Sellers Report");
            System.out.println("8. Recent Transactions");
            System.out.println("9. Stock History Report");
            System.out.println("10. Sorted Product Prices");
            System.out.println("11. Stock TreeMap Report");
            System.out.println("12. Back to Main Menu");
            choice=readInt("Enter Choice: ");
            switch(choice) {
                case 1: reportService.totalInventoryReport(); break;
                case 2: reportService.lowStockReport(); break;
                case 3: reportService.categoryReport(); break;
                case 4: reportService.revenueReport(); break;
                case 5: reportService.productSalesReport(); break;
                case 6: reportService.paymentReport(); break;
                case 7: reportService.bestSellersReport(); break;
                case 8: reportService.recentTransactionsReport(); break;
                case 9: reportService.stockHistoryReport(); break;
                case 10: reportService.sortedPriceReport(); break;
                case 11: reportService.stockMapReport(); break;
                case 12: break;
                default: System.out.println("Invalid Choice");
            }
        } while(choice!=12);
    }
}
