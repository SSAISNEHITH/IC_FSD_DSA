import java.util.Scanner;

public class s2q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter vehicle type (Bike / Car): ");
        String type = sc.next().trim().toLowerCase();
        System.out.print("Enter vehicle age (years): ");
        int age = sc.nextInt();
        System.out.print("Enter engine capacity (cc): ");
        int cc = sc.nextInt();

        double basePremium = 0;

        if (type.equals("bike")) {
            if (cc <= 150) basePremium = 1000;
            else if (cc <= 350) basePremium = 1800;
            else basePremium = 2800;
        } else if (type.equals("car")) {
            if (cc <= 1000) basePremium = 3500;
            else if (cc <= 1500) basePremium = 5500;
            else basePremium = 8500;
        } else {
            System.out.println("Invalid vehicle type.");
            sc.close();
            return;
        }

        // Age surcharge
        if (age > 10) {
            basePremium *= 1.30;
        } else if (age > 5) {
            basePremium *= 1.15;
        }

        System.out.printf("Calculated Insurance Premium: ₹%.2f%n", basePremium);
        sc.close();
    }
}
