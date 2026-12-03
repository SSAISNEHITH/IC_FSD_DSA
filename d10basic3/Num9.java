import java.util.Scanner;
public class Num9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt(), square = n * n, sum = 0;
        while (square > 0) {
            sum += square % 10;
            square /= 10;
        }
        if (sum == n) System.out.println("Neon");
        else System.out.println("Not neon");
    }
}
