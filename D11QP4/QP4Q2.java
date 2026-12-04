import java.util.Scanner;

public class QP4Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int sum = 0;

        if (num < 0) {
            num = -num;
        }

        while (num > 0) {
            int digit = num % 10;
            sum = sum + digit;
            num = num / 10;
        }

        System.out.println(sum);
        sc.close();
    }
}
