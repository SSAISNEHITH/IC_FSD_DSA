import java.util.Scanner;

public class s2q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter movie type (2D / 3D / IMAX): ");
        String movieType = sc.next().trim().toUpperCase();
        System.out.print("Enter seat category (Silver / Gold / Platinum): ");
        String seatCategory = sc.next().trim().toLowerCase();
        System.out.print("Enter number of tickets: ");
        int tickets = sc.nextInt();

        double seatPrice = 0;
        switch (seatCategory) {
            case "silver":
                seatPrice = 150;
                break;
            case "gold":
                seatPrice = 250;
                break;
            case "platinum":
                seatPrice = 400;
                break;
            default:
                System.out.println("Invalid seat category.");
                sc.close();
                return;
        }

        double formatAddon = 0;
        if (movieType.equals("3D")) {
            formatAddon = 80;
        } else if (movieType.equals("IMAX")) {
            formatAddon = 150;
        } else if (!movieType.equals("2D")) {
            System.out.println("Invalid movie type.");
            sc.close();
            return;
        }

        double totalCost = (seatPrice + formatAddon) * tickets;
        System.out.printf("Total Ticket Cost: ₹%.2f%n", totalCost);
        sc.close();
    }
}
