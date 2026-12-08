import java.util.Scanner;

public class bf30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("False");
            return;
        }
        while (n > 1) {
            if (n % 2 != 0) {
                System.out.println("False");
                return;
            }
            n = n / 2;
        }
        System.out.println("True");
    }
}
