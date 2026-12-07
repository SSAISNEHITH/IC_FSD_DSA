import java.util.Scanner;

public class s3q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive decimal number: ");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Please enter a positive integer.");
            sc.close();
            return;
        }
        if (num == 0) {
            System.out.println("Binary: 0");
            sc.close();
            return;
        }

        StringBuilder binary = new StringBuilder();
        int temp = num;
        while (temp > 0) {
            binary.insert(0, temp % 2);
            temp /= 2;
        }

        System.out.println("Binary equivalent: " + binary.toString());
        sc.close();
    }
}
