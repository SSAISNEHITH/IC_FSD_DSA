import java.util.*;

public class Q6_CountSubarraysSumGreaterThanX {
    // 6. Count the number of subarrays of size K having a sum greater than X.
    public static int countSubarraysGreaterThanX(int[] nums, int k, long x) {
        if (nums == null || nums.length < k || k <= 0) {
            return 0;
        }

        long windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        int count = (windowSum > x) ? 1 : 0;

        for (int i = k; i < nums.length; i++) {
            windowSum += nums[i] - nums[i - k];
            if (windowSum > x) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;
        long x = 7;
        System.out.println("Input: " + Arrays.toString(arr) + ", K = " + k + ", X = " + x);
        System.out.println("Count of subarrays with sum > X: " + countSubarraysGreaterThanX(arr, k, x));
    }
}
