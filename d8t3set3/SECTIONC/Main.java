package SECTIONC;

abstract class Product{
    int productId;
    String productName;
    double price;
    Product(int productId,String productName,double price){
        this.productId=productId;
        this.productName=productName;
        this.price=price;
    }
    abstract void calculateDiscount();
}
class Electronics extends Product{
    Electronics(int productId,String productName,double price){
        super(productId,productName,price);
    }
    @Override
    void calculateDiscount(){
        double discount=price*0.10;
        double finalPrice=price-discount;
        System.out.println("Product ID: "+productId);
        System.out.println("Product Name: "+productName);
        System.out.println("Original Price: "+price);
        System.out.println("Discount Amount: "+discount);
        System.out.println("Final Price: "+finalPrice);
    }
}
public class Main{
    public static void main(String[] args){
        Electronics e=new Electronics(201,"Laptop",50000);
        e.calculateDiscount();
    }
}