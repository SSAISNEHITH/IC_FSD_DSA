import java.util.Scanner;

public class s3q6 {
    static boolean isPalindrome(int n) {
        int orig = n, rev = 0;
        while (n > 0) {
            rev = rev * 10 + (n % 10);
            n /= 10;
        }
        return orig == rev;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int next = num + 1;
        while (!isPalindrome(next)) {
            next++;
        }

        System.out.println("Next palindrome greater than " + num + " is: " + next);
        sc.close();
    }
}
