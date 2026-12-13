import java.util.Scanner;

public class s4q2 {
    static long power(long x, int n) {
        if (n == 0) {
            return 1;
        }
        long half = power(x, n / 2);
        if (n % 2 == 0) {
            return half * half;
        } else {
            return x * half * half;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base (X) and exponent (N): ");
        long x = sc.nextLong();
        int n = sc.nextInt();

        System.out.println("Output: " + power(x, n));
    }
}
