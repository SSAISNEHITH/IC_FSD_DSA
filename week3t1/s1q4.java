import java.util.Scanner;

public class s1q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter passenger age: ");
        int age = sc.nextInt();
        System.out.print("Enter distance (km): ");
        double distance = sc.nextDouble();
        System.out.print("Enter class (General / Sleeper / AC): ");
        String travelClass = sc.next().trim().toLowerCase();

        double ratePerKm;
        switch (travelClass) {
            case "general":
                ratePerKm = 0.5;
                break;
            case "sleeper":
                ratePerKm = 1.2;
                break;
            case "ac":
                ratePerKm = 2.5;
                break;
            default:
                System.out.println("Invalid class selected.");
                sc.close();
                return;
        }

        double fare = distance * ratePerKm;
        if (age < 5) {
            fare = 0; // Free for kids under 5
        } else if (age <= 12) {
            fare *= 0.5; // 50% child discount
        } else if (age >= 60) {
            fare *= 0.6; // 40% senior citizen discount
        }

        System.out.printf("Total Ticket Fare: ₹%.2f%n", fare);
        sc.close();
    }
}
