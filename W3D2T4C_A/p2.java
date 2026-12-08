import java.util.Scanner;

public class p2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Not Palindrome");
            return;
        }
        int div = 1;
        while (n / div >= 10) {
            div = div * 10;
        }
        boolean isPal = true;
        while (n > 0) {
            int first = n / div;
            int last = n % 10;
            if (first != last) {
                isPal = false;
                break;
            }
            n = (n % div) / 10;
            div = div / 100;
        }
        if (isPal) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
