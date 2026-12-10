import java.util.*;

/**
 * 16. Rearrange Positive and Negative Numbers:
 * Rearrange an array so that positive and negative numbers appear alternately, wherever possible.
 * (Maintains relative order of elements; extra elements remain at the end)
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class RearrangePositiveAndNegative {
    public static int[] rearrangePosNeg(int[] arr) {
        List<Integer> positives = new ArrayList<>();
        List<Integer> negatives = new ArrayList<>();

        for (int num : arr) {
            if (num >= 0) {
                positives.add(num);
            } else {
                negatives.add(num);
            }
        }

        int[] result = new int[arr.length];
        int i = 0, j = 0, k = 0;

        // Alternate positive and negative elements
        while (i < positives.size() && j < negatives.size()) {
            result[k++] = positives.get(i++);
            result[k++] = negatives.get(j++);
        }

        // Append any remaining positives
        while (i < positives.size()) {
            result[k++] = positives.get(i++);
        }

        // Append any remaining negatives
        while (j < negatives.size()) {
            result[k++] = negatives.get(j++);
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, -4, -1, 4, -5, -6, -7};
        System.out.println("Original Array: " + Arrays.toString(arr));
        System.out.println("Rearranged Array: " + Arrays.toString(rearrangePosNeg(arr)));
    }
}
