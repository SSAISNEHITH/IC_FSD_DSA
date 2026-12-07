import java.util.Scanner;

public class s1q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double subtotal = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter price of product " + i + " (₹): ");
            double price = sc.nextDouble();
            System.out.print("Enter quantity of product " + i + ": ");
            int qty = sc.nextInt();
            subtotal += price * qty;
        }

        double discount = (subtotal > 3000) ? subtotal * 0.05 : 0;
        double discountedAmount = subtotal - discount;
        double gst = discountedAmount * 0.18;
        double finalBill = discountedAmount + gst;

        System.out.printf("Subtotal: ₹%.2f%n", subtotal);
        System.out.printf("Discount (5%% if > ₹3000): ₹%.2f%n", discount);
        System.out.printf("GST (18%%): ₹%.2f%n", gst);
        System.out.printf("Final Bill: ₹%.2f%n", finalBill);
        sc.close();
    }
}
