import java.util.Scanner;
public class basicsb4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        System.out.print("Enter rate: ");
        double rate = sc.nextDouble();
        System.out.print("Enter years: ");
        double years = sc.nextDouble();
        double interest = amount * rate * years / 100;
        System.out.println("Interest: " + interest);
    }
}
