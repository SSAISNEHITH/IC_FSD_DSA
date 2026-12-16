import java.util.HashMap;
import java.util.Map;

public class LongestEqualZerosOnes {
    public static int findMaxLength(int[] nums) {
        Map<Integer, Integer> firstIndexMap = new HashMap<>();
        firstIndexMap.put(0, -1);

        int balance = 0;
        int maxLen = 0;

        for (int i = 0; i < nums.length; i++) {
            // Treat 0 as -1 and 1 as +1
            balance += (nums[i] == 0) ? -1 : 1;

            if (firstIndexMap.containsKey(balance)) {
                maxLen = Math.max(maxLen, i - firstIndexMap.get(balance));
            } else {
                firstIndexMap.put(balance, i);
            }
        }

        return maxLen;
    }

    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 1, 1, 1, 0};
        System.out.println("Longest subarray with equal 0s and 1s: " + findMaxLength(nums));
    }
}
