
package service;
import dao.InventoryDAO;
import dao.ProductDAO;
import dao.SalesDAO;
import java.util.*;
import model.Product;
import model.Sale;
import model.StockHistory;
public class ReportService {
    private ProductDAO productDAO=new ProductDAO();
    private SalesDAO salesDAO=new SalesDAO();
    private InventoryDAO inventoryDAO=new InventoryDAO();
    public void totalInventoryReport() {
        System.out.println("\n========== TOTAL INVENTORY ==========");
        for(Product p:inventoryDAO.getAllStock()) {
            System.out.println(p.getProductId()+" | "+p.getProductName()+" | "+p.getCategory()+" | Stock: "+p.getStockQuantity());
        }
    }
    public void lowStockReport() {
        System.out.println("\n========== LOW STOCK REPORT ==========");
        for(Product p:productDAO.getLowStockProducts()) {
            System.out.println(p.getProductName()+" | Stock: "+p.getStockQuantity());
        }
    }
    public void categoryReport() {
        System.out.println("\n========== CATEGORY REPORT ==========");
        System.out.println(productDAO.getCategories());
    }
    public void revenueReport() {
        System.out.println("\n========== REVENUE REPORT ==========");
        System.out.println("Total Revenue: Rs."+salesDAO.getTotalRevenue());
        System.out.println("Average Sale: Rs."+salesDAO.getAverageSale());
        System.out.println("Total Transactions: "+salesDAO.getSaleCount());
        Sale highest=salesDAO.getHighestSale();
        if(highest!=null) {
            System.out.println("Highest Sale ID: "+highest.getSaleId());
            System.out.println("Highest Sale Amount: Rs."+highest.getTotalAmount());
        }
    }
    public void productSalesReport() {
        System.out.println("\n========== PRODUCT SALES REPORT ==========");
        HashMap<Integer,Integer> sales=salesDAO.getProductSales();
        for(Map.Entry<Integer,Integer> entry:sales.entrySet()) {
            Product p=productDAO.searchProduct(entry.getKey());
            String name=p==null?"Unknown Product":p.getProductName();
            System.out.println(name+" | Quantity Sold: "+entry.getValue());
        }
    }
    public void paymentReport() {
        System.out.println("\n========== PAYMENT REPORT ==========");
        String[] modes={"CASH","UPI","CARD"};
        for(String mode:modes) {
            double total=0;
            for(Sale s:salesDAO.getSalesByPaymentMode(mode)) {
                total+=s.getTotalAmount();
            }
            System.out.println(mode+" Total: Rs."+total);
        }
    }
    public void bestSellersReport() {
        System.out.println("\n========== BEST SELLING PRODUCTS ==========");
        HashMap<Integer,Integer> sales=salesDAO.getProductSales();
        ArrayList<Map.Entry<Integer,Integer>> list=new ArrayList<>(sales.entrySet());
        list.sort((a,b)->b.getValue().compareTo(a.getValue()));
        for(Map.Entry<Integer,Integer> entry:list) {
            Product p=productDAO.searchProduct(entry.getKey());
            String name=p==null?"Unknown Product":p.getProductName();
            System.out.println(name+" | Sold: "+entry.getValue());
        }
    }
    public void recentTransactionsReport() {
        System.out.println("\n========== RECENT TRANSACTIONS ==========");
        LinkedHashMap<Integer,Sale> recent=salesDAO.getRecentSales(10);
        for(Sale s:recent.values()) {
            System.out.println("Sale ID: "+s.getSaleId()+" | Customer: "+s.getCustomerId()+" | Amount: Rs."+s.getTotalAmount()+" | Mode: "+s.getPaymentMode()+" | Date: "+s.getSaleDate());
        }
    }
    public void stockHistoryReport() {
        System.out.println("\n========== STOCK HISTORY ==========");
        ArrayList<StockHistory> history=inventoryDAO.getStockHistory();
        for(StockHistory h:history) {
            System.out.println("History ID: "+h.getHistoryId()+" | Product ID: "+h.getProductId()+" | Type: "+h.getChangeType()+" | Quantity: "+h.getQuantity()+" | Date: "+h.getChangeDate());
        }
    }
    public void sortedPriceReport() {
        System.out.println("\n========== SORTED PRODUCT PRICES ==========");
        TreeSet<Double> prices=productDAO.getPrices();
        System.out.println(prices);
    }
    public void stockMapReport() {
        System.out.println("\n========== STOCK TREE MAP ==========");
        TreeMap<Integer,Integer> stock=inventoryDAO.getStockTreeMap();
        for(Map.Entry<Integer,Integer> entry:stock.entrySet()) {
            System.out.println("Product ID: "+entry.getKey()+" | Stock: "+entry.getValue());
        }
    }
}
