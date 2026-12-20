import java.util.*;

public class Q1_MaxAverageSubarray {
    // 1. Find the maximum average of any subarray of size K.
    public static double findMaxAverage(int[] nums, int k) {
        if (nums == null || nums.length < k || k <= 0) {
            throw new IllegalArgumentException("Invalid array or window size K");
        }

        long windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        long maxSum = windowSum;
        for (int i = k; i < nums.length; i++) {
            windowSum += nums[i] - nums[i - k];
            if (windowSum > maxSum) {
                maxSum = windowSum;
            }
        }

        return (double) maxSum / k;
    }

    public static void main(String[] args) {
        int[] arr = {1, 12, -5, -6, 50, 3};
        int k = 4;
        System.out.println("Input: " + Arrays.toString(arr) + ", K = " + k);
        System.out.println("Maximum Average: " + findMaxAverage(arr, k));
    }
}
