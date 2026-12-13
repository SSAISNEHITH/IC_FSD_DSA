import java.util.Scanner;

public class s5q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = Math.abs(sc.nextInt());

        int evenCount = 0;
        int oddCount = 0;

        if (num == 0) {
            evenCount = 1;
        } else {
            while (num > 0) {
                int digit = num % 10;
                if (digit % 2 == 0) {
                    evenCount++;
                } else {
                    oddCount++;
                }
                num = num / 10;
            }
        }

        System.out.println("Even Digits: " + evenCount);
        System.out.println("Odd Digits: " + oddCount);
        sc.close();
    }
}
