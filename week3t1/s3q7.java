import java.util.Scanner;

public class s3q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long num = Math.abs(sc.nextLong());

        int primeCount = 0, evenCount = 0, oddCount = 0;

        if (num == 0) {
            evenCount = 1;
        } else {
            while (num > 0) {
                int d = (int) (num % 10);
                if (d == 2 || d == 3 || d == 5 || d == 7) {
                    primeCount++;
                }
                if (d % 2 == 0) {
                    evenCount++;
                } else {
                    oddCount++;
                }
                num /= 10;
            }
        }

        System.out.println("Prime digits count: " + primeCount);
        System.out.println("Even digits count:  " + evenCount);
        System.out.println("Odd digits count:   " + oddCount);
        sc.close();
    }
}
