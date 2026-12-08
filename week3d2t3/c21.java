import java.util.Scanner;

public class c21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter N=");
        int n = sc.nextInt();
        int p = 1;
        while (p <= n) {
            System.out.print(p + " ");
            p *= 2;
        }
    }
}