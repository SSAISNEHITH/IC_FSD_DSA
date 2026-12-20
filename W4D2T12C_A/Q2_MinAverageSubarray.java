import java.util.*;

public class Q2_MinAverageSubarray {
    // 2. Find the minimum average of any subarray of size K.
    public static double findMinAverage(int[] nums, int k) {
        if (nums == null || nums.length < k || k <= 0) {
            throw new IllegalArgumentException("Invalid array or window size K");
        }

        long windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        long minSum = windowSum;
        for (int i = k; i < nums.length; i++) {
            windowSum += nums[i] - nums[i - k];
            if (windowSum < minSum) {
                minSum = windowSum;
            }
        }

        return (double) minSum / k;
    }

    public static void main(String[] args) {
        int[] arr = {3, 7, 90, 20, 10, 50, 40};
        int k = 3;
        System.out.println("Input: " + Arrays.toString(arr) + ", K = " + k);
        System.out.println("Minimum Average: " + findMinAverage(arr, k));
    }
}
