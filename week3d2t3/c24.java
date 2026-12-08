import java.util.Scanner;

public class c24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number=");
        int n = sc.nextInt();
        boolean isPowerOfTwo = true;
        if (n <= 0) {
            isPowerOfTwo = false;
        } else {
            while (n > 1) {
                if (n % 2 != 0) {
                    isPowerOfTwo = false;
                    break;
                }
                n /= 2;
            }
        }
        if (isPowerOfTwo) {
            System.out.println("Power of 2");
        } else {
            System.out.println("Not a power of 2");
        }
    }
}