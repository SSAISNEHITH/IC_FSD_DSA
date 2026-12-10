import java.util.Arrays;

/**
 * 14. Pair with Minimum Difference:
 * Find two elements whose absolute difference is minimum.
 * Time Complexity: O(N log N)
 * Space Complexity: O(1) (ignoring sort space)
 */
public class PairWithMinimumDifference {
    public static int[] findMinDiffPair(int[] arr) {
        if (arr == null || arr.length < 2) {
            return new int[0];
        }

        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        int minDiff = Integer.MAX_VALUE;
        int[] bestPair = new int[2];

        for (int i = 0; i < sorted.length - 1; i++) {
            int diff = sorted[i + 1] - sorted[i];
            if (diff < minDiff) {
                minDiff = diff;
                bestPair[0] = sorted[i];
                bestPair[1] = sorted[i + 1];
            }
        }
        return bestPair;
    }

    public static void main(String[] args) {
        int[] arr = {3, 8, 15, 17, 25, 10};
        int[] pair = findMinDiffPair(arr);
        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("Pair with Minimum Difference: " + Arrays.toString(pair)
                + " (Difference = " + Math.abs(pair[1] - pair[0]) + ")");
    }
}
