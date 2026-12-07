import java.util.Scanner;

public class s1q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double MIN_BALANCE = 1000.0;

        System.out.print("Enter current account balance (₹): ");
        double balance = sc.nextDouble();
        System.out.print("Enter withdrawal amount (₹): ");
        double withdraw = sc.nextDouble();

        if (withdraw <= 0 || withdraw % 100 != 0) {
            System.out.println("Invalid withdrawal amount. Must be positive and a multiple of ₹100.");
        } else if (withdraw > balance) {
            System.out.println("Transaction failed: Insufficient funds.");
        } else if ((balance - withdraw) < MIN_BALANCE) {
            System.out.printf("Transaction failed: Minimum balance of ₹%.2f must be maintained.%n", MIN_BALANCE);
        } else {
            balance -= withdraw;
            System.out.printf("Withdrawal successful! Remaining balance: ₹%.2f%n", balance);
        }
        sc.close();
    }
}
