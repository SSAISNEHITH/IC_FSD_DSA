import java.util.Scanner;

public class s3q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first term (a): ");
        double a = sc.nextDouble();
        System.out.print("Enter common difference (d): ");
        double d = sc.nextDouble();
        System.out.print("Enter number of terms (n): ");
        int n = sc.nextInt();

        double sum = 0;
        System.out.print("AP Series: ");
        for (int i = 0; i < n; i++) {
            double term = a + i * d;
            System.out.print(term + (i < n - 1 ? ", " : ""));
            sum += term;
        }
        System.out.println("
Sum of AP: " + sum);
        sc.close();
    }
}
