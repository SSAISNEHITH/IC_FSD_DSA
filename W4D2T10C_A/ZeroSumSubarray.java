import java.util.HashSet;
import java.util.Set;

public class ZeroSumSubarray {
    public static boolean hasZeroSumSubarray(int[] nums) {
        Set<Integer> seenPrefixSums = new HashSet<>();
        int prefixSum = 0;

        for (int num : nums) {
            prefixSum += num;
            if (prefixSum == 0 || seenPrefixSums.contains(prefixSum)) {
                return true;
            }
            seenPrefixSums.add(prefixSum);
        }

        return false;
    }

    public static void main(String[] args) {
        int[] nums = {4, 2, -3, 1, 6};
        System.out.println("Contains zero-sum subarray: " + hasZeroSumSubarray(nums));
    }
}
