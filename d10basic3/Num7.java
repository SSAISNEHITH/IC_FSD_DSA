import java.util.Scanner;
public class Num7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt(), temp = n, sum = 0;
        while (temp > 0) {
            int d = temp % 10, fact = 1;
            for (int i = 1; i <= d; i++) fact *= i;
            sum += fact;
            temp /= 10;
        }
        if (sum == n) System.out.println("Strong");
        else System.out.println("Not strong");
    }
}
