// 3. Find the maximum sum of a subarray with alternating signs.
import java.util.Scanner;

public class advq3 {
    public static int maxAlternatingSignSubarraySum(int[] arr) {
        int n = arr.length;
        if (n == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }

        // Note: 0 is neutral and cannot have a strictly opposite sign
        int currSum = arr[0];
        int maxSum = arr[0];

        for (int i = 1; i < n; i++) {
            boolean oppositeSigns = (arr[i] > 0 && arr[i - 1] < 0) || (arr[i] < 0 && arr[i - 1] > 0);
            if (oppositeSigns) {
                currSum = Math.max(arr[i], currSum + arr[i]);
            } else {
                currSum = arr[i];
            }
            maxSum = Math.max(maxSum, currSum);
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

        System.out.println("Maximum alternating-sign subarray sum: " + maxAlternatingSignSubarraySum(arr));
        sc.close();
    }
}
