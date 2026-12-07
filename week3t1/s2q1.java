import java.util.Scanner;

public class s2q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks percentage: ");
        double marks = sc.nextDouble();
        System.out.print("Enter attendance percentage: ");
        double attendance = sc.nextDouble();
        System.out.print("Enter annual family income (₹): ");
        double income = sc.nextDouble();

        if (marks >= 85 && attendance >= 80 && income <= 250000) {
            System.out.println("Eligible for 100% Merit-cum-Means Scholarship.");
        } else if (marks >= 75 && attendance >= 75 && income <= 500000) {
            System.out.println("Eligible for 50% Partial Scholarship.");
        } else {
            System.out.println("Not eligible for scholarship.");
        }
        sc.close();
    }
}
