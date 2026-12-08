import java.util.Scanner;

public class p4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 0) {
            n = -n;
        }
        int maxDigit = 0;
        while (n > 0) {
            int d = n % 10;
            if (d > maxDigit) {
                maxDigit = d;
            }
            n = n / 10;
        }
        System.out.println(maxDigit);
    }
}
