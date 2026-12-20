// 8. Find the maximum sum of a subarray after replacing at most K negative elements with zero.
import java.util.Scanner;

public class advq8 {
    public static int maxSumAfterReplacingAtMostKNegatives(int[] arr, int k) {
        int n = arr.length;
        if (n == 0 || k < 0) {
            throw new IllegalArgumentException("Invalid array or K");
        }

        // dp[j] = max subarray sum ending at current index using at most j replacements
        int[] dp = new int[k + 1];
        for (int j = 0; j <= k; j++) {
            dp[j] = (j > 0 && arr[0] < 0) ? 0 : arr[0];
        }

        int maxSum = dp[k];

        for (int i = 1; i < n; i++) {
            // Iterate j downwards so dp[j - 1] refers to index i - 1
            for (int j = k; j >= 0; j--) {
                int keepCurrent = Math.max(arr[i], dp[j] + arr[i]);
                if (j > 0 && arr[i] < 0) {
                    int replaceCurrent = Math.max(0, dp[j - 1]);
                    dp[j] = Math.max(keepCurrent, replaceCurrent);
                } else {
                    dp[j] = keepCurrent;
                }
            }
            maxSum = Math.max(maxSum, dp[k]);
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

        System.out.println("Maximum subarray sum (replacing at most K negatives with 0): "
                + maxSumAfterReplacingAtMostKNegatives(arr, k));
        sc.close();
    }
}
