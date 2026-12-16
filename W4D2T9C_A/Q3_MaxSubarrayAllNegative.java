import java.util.*;

public class Q3_MaxSubarrayAllNegative {
    // Standard Kadane's initialized with nums[0] handles all-negative arrays seamlessly
    // by returning the largest (least negative) single element.
    public static int maxSubArrayAllNegative(int[] nums) {
        int currentSum = nums[0];
        int maxSum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter negative array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Maximum Subarray Sum (All Negative): " + maxSubArrayAllNegative(arr));
        sc.close();
    }
}
