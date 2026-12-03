import java.util.Scanner;
public class Num10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt(), temp = n, sum = 0, product = 1;
        while (temp > 0) {
            int d = temp % 10;
            sum += d;
            product *= d;
            temp /= 10;
        }
        if (sum == product) System.out.println("Spy");
        else System.out.println("Not spy");
    }
}
