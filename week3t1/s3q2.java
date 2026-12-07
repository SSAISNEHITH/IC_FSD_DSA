import java.util.Scanner;

public class s3q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String numStr = sc.next().trim();

        for (int i = 0; i < numStr.length(); i++) {
            char digit = numStr.charAt(i);
            for (int j = 0; j <= i; j++) {
                System.out.print(digit);
            }
            if (i < numStr.length() - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
        sc.close();
    }
}
