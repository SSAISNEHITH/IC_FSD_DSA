import java.util.*;

public class Q8_LongestSubarrayAtMostKDistinct {
    // 8. Find the longest subarray containing at most K distinct elements.
    public static int[] longestSubarrayAtMostKDistinct(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }

        Map<Integer, Integer> freqMap = new HashMap<>();
        int left = 0;
        int maxLen = 0;
        int bestStart = 0;

        for (int right = 0; right < nums.length; right++) {
            freqMap.put(nums[right], freqMap.getOrDefault(nums[right], 0) + 1);

            while (freqMap.size() > k) {
                int leftVal = nums[left];
                int count = freqMap.get(leftVal);
                if (count == 1) {
                    freqMap.remove(leftVal);
                } else {
                    freqMap.put(leftVal, count - 1);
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
        int[] arr = {1, 2, 1, 2, 3};
        int k = 2;
        int[] longest = longestSubarrayAtMostKDistinct(arr, k);
        System.out.println("Input: " + Arrays.toString(arr) + ", K = " + k);
        System.out.println("Longest subarray (length " + longest.length + "): " + Arrays.toString(longest));
    }
}
