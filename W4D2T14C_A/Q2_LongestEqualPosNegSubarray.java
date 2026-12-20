import java.util.*;

/**
 * 2. Find the longest subarray having an equal number of positive and negative elements.
 * Approach: Replace positive numbers with +1, negative numbers with -1, and zeros with 0.
 * Track the first occurrence of each prefix sum in a HashMap to maximize subarray length.
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class Q2_LongestEqualPosNegSubarray {

    public static int longestEqualPosNegSubarray(int[] arr) {
        Map<Integer, Integer> firstOccurrence = new HashMap<>();
        firstOccurrence.put(0, -1); // Prefix sum 0 at index -1

        int prefixSum = 0;
        int maxLength = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                prefixSum += 1;
            } else if (arr[i] < 0) {
                prefixSum -= 1;
            }
            // Note: If arr[i] == 0, prefixSum remains unchanged (0 doesn't affect pos/neg balance)

            if (firstOccurrence.containsKey(prefixSum)) {
                maxLength = Math.max(maxLength, i - firstOccurrence.get(prefixSum));
            } else {
                firstOccurrence.put(prefixSum, i);
            }
        }
        return maxLength;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            System.out.println("Enter array elements:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            System.out.println("Longest subarray length with equal positive and negative elements: " + longestEqualPosNegSubarray(arr));
        } else {
            // Sample test case
            int[] sample = {-1, 2, -3, 4, 5, -6};
            System.out.println("Sample Array: " + Arrays.toString(sample));
            System.out.println("Longest subarray length with equal positive and negative elements: " + longestEqualPosNegSubarray(sample));
        }
        sc.close();
    }
}
