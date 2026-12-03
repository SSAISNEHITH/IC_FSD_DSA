import java.util.Scanner;

public class QP2Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter principal: ");
        double p = sc.nextDouble();

        System.out.print("Enter rate: ");
        double r = sc.nextDouble();

        System.out.print("Enter time: ");
        double t = sc.nextDouble();

        double si = (p * r * t) / 100;
        double total = p + si;

        System.out.println("Simple Interest: " + si);
        System.out.println("Total Repayment: " + total);
        sc.close();
    }
}
