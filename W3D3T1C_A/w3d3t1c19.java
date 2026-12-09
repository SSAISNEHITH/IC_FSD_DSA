import java.util.Scanner;

public class w3d3t1c19 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = scanner.nextInt();
        int[] arr = new int[n - 1];

        long actualSum = 0;
        System.out.println("Enter " + (n - 1) + " elements:");
        for (int i = 0; i < n - 1; i++) {
            arr[i] = scanner.nextInt();
            actualSum += arr[i];
        }

        long expectedSum = (long) n * (n + 1) / 2;
        long missing = expectedSum - actualSum;

        System.out.println("The missing number is: " + missing);
        scanner.close();
    }
}