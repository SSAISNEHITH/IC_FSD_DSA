import java.util.HashMap;
import java.util.Map;

public class LongestSubarraySumK {
    public static int longestSubarray(int[] nums, int k) {
        Map<Integer, Integer> firstIndexMap = new HashMap<>();
        int prefixSum = 0;
        int maxLen = 0;

        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];

            if (prefixSum == k) {
                maxLen = i + 1;
            } else if (firstIndexMap.containsKey(prefixSum - k)) {
                maxLen = Math.max(maxLen, i - firstIndexMap.get(prefixSum - k));
            }

            firstIndexMap.putIfAbsent(prefixSum, i);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        int[] nums = {10, 5, 2, 7, 1, -10};
        int k = 15;
        System.out.println("Longest subarray length with sum " + k + ": " + longestSubarray(nums, k));
    }
}
