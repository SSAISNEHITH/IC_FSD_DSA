import java.util.Scanner;

public class s2q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter order amount (₹): ");
        double orderAmount = sc.nextDouble();
        System.out.print("Enter delivery distance (km): ");
        double distance = sc.nextDouble();
        System.out.print("Is customer a Prime/Plus member? (true/false): ");
        boolean isMember = sc.nextBoolean();

        double deliveryCharge = 0;

        if (isMember || orderAmount >= 500) {
            deliveryCharge = 0;
        } else {
            if (distance <= 5) {
                deliveryCharge = 30;
            } else if (distance <= 15) {
                deliveryCharge = 60;
            } else {
                deliveryCharge = 60 + (distance - 15) * 5;
            }
        }

        System.out.printf("Delivery Charge: ₹%.2f%n", deliveryCharge);
        System.out.printf("Total Payable: ₹%.2f%n", (orderAmount + deliveryCharge));
        sc.close();
    }
}
