import java.util.Scanner;

public class c22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number=");
        int n = sc.nextInt();
        int count = 0;
        while (n != 0) {
            n /= 5;
            count++;
        }
        System.out.println("Number of divisions by 5 = " + count);
    }
}