import java.util.Scanner;

public class c25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter N=");
        int n = sc.nextInt();
        if (n < 1) {
            System.out.println("No power of 2 <= " + n);
        } else {
            int p = 1;
            while (p * 2 <= n) {
                p *= 2;
            }
            System.out.println("Largest power of 2 <= " + n + " is " + p);
        }
    }
}