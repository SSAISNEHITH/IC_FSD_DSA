import java.util.Scanner;
public class basicsb2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter distance: ");
        double distance = sc.nextDouble();
        System.out.print("Enter mileage: ");
        double mileage = sc.nextDouble();
        System.out.print("Enter fuel price: ");
        double price = sc.nextDouble();
        double cost = distance / mileage * price;
        System.out.println("Fuel cost: " + cost);
    }
}
