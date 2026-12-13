import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class s8q2 {
    private static int sumOfSquares(int n) {
        int sum = 0;
        while (n > 0) {
            int d = n % 10;
            sum += d * d;
            n /= 10;
        }
        return sum;
    }

    public static boolean isHappy(int n) {
        Set<Integer> seen = new HashSet<>();
        while (n != 1 && !seen.contains(n)) {
            seen.add(n);
            n = sumOfSquares(n);
        }
        return n == 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();

        if (n > 0 && isHappy(n)) {
            System.out.println("Happy Number");
        } else {
            System.out.println("Not Happy Number");
        }
        sc.close();
    }
}
