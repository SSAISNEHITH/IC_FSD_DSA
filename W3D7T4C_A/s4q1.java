import java.util.Scanner;

public class s4q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int n = sc.nextInt();

        if (n == 0) {
            System.out.println("0");
            return;
        }

        int[] binary = new int[32];
        int index = 0;

        while (n > 0) {
            binary[index++] = n % 2;
            n = n / 2;
        }

        for (int i = index - 1; i >= 0; i--) {
            System.out.print(binary[i]);
        }
        System.out.println();
    }
}
