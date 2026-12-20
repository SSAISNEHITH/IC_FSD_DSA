import java.util.*;

public class Q9_LongestSubarrayAtMostKOdd {
    // 9. Find the longest subarray containing at most K odd numbers.
    public static int[] longestSubarrayAtMostKOdd(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k < 0) {
            return new int[0];
        }

        int left = 0;
        int oddCount = 0;
        int maxLen = 0;
        int bestStart = 0;

        for (int right = 0; right < nums.length; right++) {
            if (Math.abs(nums[right] % 2) == 1) {
                oddCount++;
            }

            while (oddCount > k) {
                if (Math.abs(nums[left] % 2) == 1) {
                    oddCount--;
                }
                left++;
            }

            if (right - left + 1 > maxLen) {
                maxLen = right - left + 1;
                bestStart = left;
            }
        }

        return Arrays.copyOfRange(nums, bestStart, bestStart + maxLen);
    }

    public static void main(String[] args) {
        int[] arr = {2, 1, 4, 3, 5, 6, 7, 8};
        int k = 2;
        int[] longest = longestSubarrayAtMostKOdd(arr, k);
        System.out.println("Input: " + Arrays.toString(arr) + ", K = " + k);
        System.out.println("Longest subarray (length " + longest.length + "): " + Arrays.toString(longest));
    }
}
