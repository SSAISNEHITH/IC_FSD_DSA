// 1. Find the maximum sum of a subarray containing at least K elements.
import java.util.Scanner;

public class advq1 {
    public static int maxSumAtLeastK(int[] arr, int k) {
        int n = arr.length;
        if (n < k || k <= 0) {
            throw new IllegalArgumentException("Invalid array size or K");
        }

        // Standard Kadane's algorithm: max subarray sum ending at index i
        int[] maxEndingHere = new int[n];
        maxEndingHere[0] = arr[0];
        for (int i = 1; i < n; i++) {
            maxEndingHere[i] = Math.max(arr[i], maxEndingHere[i - 1] + arr[i]);
        }

        // Sum of the first window of size K
        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        int maxSum = windowSum;
        // Slide window of size K and optionally attach maxEndingHere[i - k]
        for (int i = k; i < n; i++) {
            windowSum += arr[i] - arr[i - k];
            maxSum = Math.max(maxSum, windowSum);
            maxSum = Math.max(maxSum, windowSum + maxEndingHere[i - k]);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " Elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter K: ");
        int k = sc.nextInt();

        System.out.println("Maximum sum (at least K elements): " + maxSumAtLeastK(arr, k));
        sc.close();
    }
}
