import java.util.HashMap;
import java.util.Map;

public class SubarraySumDivisibleByK {
    public static int subarraysDivByK(int[] nums, int k) {
        Map<Integer, Integer> remainderFreq = new HashMap<>();
        remainderFreq.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int num : nums) {
            prefixSum += num;
            int remainder = ((prefixSum % k) + k) % k; // Handles negative prefix sums

            if (remainderFreq.containsKey(remainder)) {
                count += remainderFreq.get(remainder);
            }
            remainderFreq.put(remainder, remainderFreq.getOrDefault(remainder, 0) + 1);
        }

        return count;
    }

    public static void main(String[] args) {
        int[] nums = {4, 5, 0, -2, -3, 1};
        int k = 5;
        System.out.println("Number of subarrays divisible by " + k + ": " + subarraysDivByK(nums, k));
    }
}
