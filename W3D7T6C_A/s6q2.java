import java.util.Scanner;

public class s6q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        
        int square = n * n;
        int sum = 0;
        
        while (square > 0) {
            sum += square % 10;
            square /= 10;
        }
        
        if (sum == n) {
            System.out.println("Neon Number");
        } else {
            System.out.println("Not Neon Number");
        }
        sc.close();
    }
}
