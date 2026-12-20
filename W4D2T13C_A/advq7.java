// 7. Find the maximum sum of a subarray after replacing one negative element with zero.
import java.util.Scanner;

public class advq7 {
    public static int maxSumAfterReplacingOneNegative(int[] arr) {
        int n = arr.length;
        if (n == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }

        // noReplace: max subarray sum ending at i without replacing any negative with 0
        // oneReplace: max subarray sum ending at i with at most one negative replaced by 0
        int noReplace = arr[0];
        int oneReplace = Math.max(arr[0], 0);
        int maxSum = Math.max(noReplace, oneReplace);

        for (int i = 1; i < n; i++) {
            int replacedVal = (arr[i] < 0) ? 0 : arr[i];
            // Either continue an already-replaced subarray with arr[i],
            // or replace arr[i] itself (extending noReplace or starting fresh at replacedVal)
            oneReplace = Math.max(
                oneReplace + arr[i],
                Math.max(noReplace + replacedVal, replacedVal)
            );
            noReplace = Math.max(arr[i], noReplace + arr[i]);

            maxSum = Math.max(maxSum, Math.max(noReplace, oneReplace));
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

        System.out.println("Maximum subarray sum (replacing at most one negative with 0): "
                + maxSumAfterReplacingOneNegative(arr));
        sc.close();
    }
}
