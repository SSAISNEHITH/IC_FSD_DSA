import java.util.Scanner;

public class c29 {
    static void printReverse(int n) {
        if (n < 1) {
            return;
        }
        System.out.print(n + " ");
        printReverse(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter N=");
        int n = sc.nextInt();
        printReverse(n);
    }
}