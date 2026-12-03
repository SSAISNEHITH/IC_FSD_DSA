import java.util.Scanner;

public class QP2Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int pin = 1234;
        int attempts = 3;
        boolean correct = false;

        while (attempts > 0) {
            System.out.print("Enter 4-digit PIN: ");
            int enteredPin = sc.nextInt();

            if (enteredPin == pin) {
                correct = true;
                break;
            }

            attempts--;
            if (attempts > 0) {
                System.out.println("Wrong PIN. Attempts left: " + attempts);
            }
        }

        if (correct) {
            System.out.println("Access Granted");
        } else {
            System.out.println("Account Temporarily Locked");
        }

        sc.close();
    }
}
