import java.util.Scanner;

public class bf4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 0) {
            n = -n;
        }
        if (n == 0) {
            System.out.println(0);
            return;
        }
        int[] digits = new int[20];
        int count = 0;
        while (n > 0) {
            digits[count] = n % 10;
            count++;
            n = n / 10;
        }
        int maxDigit = digits[0];
        for (int i = 1; i < count; i++) {
            if (digits[i] > maxDigit) {
                maxDigit = digits[i];
            }
        }
        System.out.println(maxDigit);
    }
}
