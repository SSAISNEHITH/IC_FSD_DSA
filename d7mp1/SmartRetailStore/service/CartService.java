
package service;
import dao.ProductDAO;
import java.util.*;
import model.CartItem;
import model.Product;
public class CartService {
    private LinkedList<CartItem> cart=new LinkedList<>();
    private LinkedHashSet<Integer> recentlyViewed=new LinkedHashSet<>();
    private ProductDAO productDAO=new ProductDAO();
    private int customerId;
    public void setCustomerId(int customerId) {
        this.customerId=customerId;
    }
    public int getCustomerId() {
        return customerId;
    }
    public boolean hasCustomer() {
        return customerId>0;
    }
    public void viewProducts() {
        ArrayList<Product> products=productDAO.getAllProducts();
        for(Product p:products) {
            System.out.println(p.getProductId()+" | "+p.getProductName()+" | Rs."+p.getPrice()+" | Stock: "+p.getStockQuantity());
        }
    }
    public boolean addToCart(int productId,int quantity) {
        if(quantity<=0) {
            System.out.println("Invalid Quantity");
            return false;
        }
        Product p=productDAO.searchProduct(productId);
        if(p==null) {
            System.out.println("Product Not Found");
            return false;
        }
        recentlyViewed.add(productId);
        int existingQuantity=0;
        CartItem existingItem=null;
        for(CartItem item:cart) {
            if(item.getProduct().getProductId()==productId) {
                existingQuantity=item.getQuantity();
                existingItem=item;
                break;
            }
        }
        if(existingQuantity+quantity>p.getStockQuantity()) {
            System.out.println("Insufficient Stock");
            return false;
        }
        if(existingItem!=null) {
            existingItem.setQuantity(existingQuantity+quantity);
        } else {
            cart.add(new CartItem(p,quantity));
        }
        System.out.println("Product Added To Cart");
        return true;
    }
    public void viewCart() {
        if(cart.isEmpty()) {
            System.out.println("Cart Is Empty");
            return;
        }
        System.out.println("PRODUCT ID\tPRODUCT\tQUANTITY\tPRICE\tSUBTOTAL");
        for(CartItem item:cart) {
            Product p=item.getProduct();
            System.out.println(p.getProductId()+"\t"+p.getProductName()+"\t"+item.getQuantity()+"\t"+p.getPrice()+"\t"+item.getSubtotal());
        }
        System.out.println("Total Amount: Rs."+calculateTotal());
    }
    public boolean updateQuantity(int productId,int quantity) {
        if(quantity<=0) {
            System.out.println("Quantity Must Be Greater Than Zero");
            return false;
        }
        for(CartItem item:cart) {
            if(item.getProduct().getProductId()==productId) {
                Product latest=productDAO.searchProduct(productId);
                if(latest==null || quantity>latest.getStockQuantity()) {
                    System.out.println("Insufficient Stock");
                    return false;
                }
                item.setQuantity(quantity);
                item.getProduct().setPrice(latest.getPrice());
                item.getProduct().setStockQuantity(latest.getStockQuantity());
                System.out.println("Cart Quantity Updated");
                return true;
            }
        }
        System.out.println("Product Not Found In Cart");
        return false;
    }
    public boolean removeFromCart(int productId) {
        Iterator<CartItem> iterator=cart.iterator();
        while(iterator.hasNext()) {
            CartItem item=iterator.next();
            if(item.getProduct().getProductId()==productId) {
                iterator.remove();
                System.out.println("Product Removed From Cart");
                return true;
            }
        }
        System.out.println("Product Not Found In Cart");
        return false;
    }
    public double calculateTotal() {
        double total=0;
        for(CartItem item:cart) total+=item.getSubtotal();
        return total;
    }
    public LinkedList<CartItem> getCartItems() {
        return cart;
    }
    public LinkedHashSet<Integer> getRecentlyViewed() {
        return recentlyViewed;
    }
    public void clearCart() {
        cart.clear();
    }
    public boolean isEmpty() {
        return cart.isEmpty();
    }
}
