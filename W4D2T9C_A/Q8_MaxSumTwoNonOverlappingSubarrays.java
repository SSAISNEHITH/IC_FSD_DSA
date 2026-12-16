import java.util.*;

public class Q8_MaxSumTwoNonOverlappingSubarrays {
    // Finds maximum sum of two non-overlapping contiguous subarrays of any lengths >= 1
    public static int maxSumTwoNonOverlapping(int[] nums) {
        int n = nums.length;
        if (n < 2) return 0;

        int[] leftMax = new int[n];
        int[] rightMax = new int[n];

        // Best subarray ending at or before i
        int curr = nums[0];
        leftMax[0] = nums[0];
        for (int i = 1; i < n; i++) {
            curr = Math.max(nums[i], curr + nums[i]);
            leftMax[i] = Math.max(leftMax[i - 1], curr);
        }

        // Best subarray starting at or after i
        curr = nums[n - 1];
        rightMax[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            curr = Math.max(nums[i], curr + nums[i]);
            rightMax[i] = Math.max(rightMax[i + 1], curr);
        }

        int maxTotal = Integer.MIN_VALUE;
        for (int i = 0; i < n - 1; i++) {
            maxTotal = Math.max(maxTotal, leftMax[i] + rightMax[i + 1]);
        }
        return maxTotal;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size (at least 2): ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Maximum Sum of Two Non-Overlapping Subarrays: " + maxSumTwoNonOverlapping(arr));
        sc.close();
    }
}
