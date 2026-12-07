import java.util.Scanner;

public class s2q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter employee performance score (0 - 100): ");
        int score = sc.nextInt();

        if (score < 0 || score > 100) {
            System.out.println("Invalid score.");
        } else if (score >= 90) {
            System.out.println("Rating: Excellent");
        } else if (score >= 75) {
            System.out.println("Rating: Good");
        } else if (score >= 50) {
            System.out.println("Rating: Average");
        } else {
            System.out.println("Rating: Needs Improvement");
        }
        sc.close();
    }
}
