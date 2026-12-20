import java.util.*;

public class Q7_WindowMaxDistinctElements {
    // 7. Find the window of size K with the maximum number of distinct elements.
    // Returns the subarray of size K with the maximum distinct count (first occurrence if tied).
    public static int[] findWindowWithMaxDistinct(int[] nums, int k) {
        if (nums == null || nums.length < k || k <= 0) {
            return new int[0];
        }

        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int i = 0; i < k; i++) {
            freqMap.put(nums[i], freqMap.getOrDefault(nums[i], 0) + 1);
        }

        int maxDistinct = freqMap.size();
        int bestStart = 0;

        for (int i = k; i < nums.length; i++) {
            int outElem = nums[i - k];
            int count = freqMap.get(outElem);
            if (count == 1) {
                freqMap.remove(outElem);
            } else {
                freqMap.put(outElem, count - 1);
            }

            int inElem = nums[i];
            freqMap.put(inElem, freqMap.getOrDefault(inElem, 0) + 1);

            if (freqMap.size() > maxDistinct) {
                maxDistinct = freqMap.size();
                bestStart = i - k + 1;
            }
        }

        return Arrays.copyOfRange(nums, bestStart, bestStart + k);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 3, 4, 2, 3};
        int k = 4;
        int[] bestWindow = findWindowWithMaxDistinct(arr, k);
        System.out.println("Input: " + Arrays.toString(arr) + ", K = " + k);
        System.out.println("Window with max distinct elements: " + Arrays.toString(bestWindow));
    }
}
