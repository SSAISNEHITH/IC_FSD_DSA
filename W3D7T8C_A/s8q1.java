import java.util.Scanner;

public class s8q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLong()) return;
        long n = Math.abs(sc.nextLong());
        int sum = 0;

        while (n > 0) {
            int digit = (int) (n % 10);
            if (digit == 2 || digit == 3 || digit == 5 || digit == 7) {
                sum += digit;
            }
            n /= 10;
        }

        System.out.println(sum);
        sc.close();
    }
}
