import java.util.*;

/**
 * 4. Find the longest subarray whose sum is divisible by K.
 * Approach: Two prefix sums having the same remainder modulo K yield a subarray divisible by K.
 * Handle negative remainders using: ((prefixSum % k) + k) % k.
 * Time Complexity: O(N)
 * Space Complexity: O(min(N, K))
 */
public class Q4_LongestSubarraySumDivisibleByK {

    public static int longestSubarrayDivisibleByK(int[] arr, int k) {
        if (k == 0) return 0;
        k = Math.abs(k);

        Map<Integer, Integer> remainderFirstIndex = new HashMap<>();
        remainderFirstIndex.put(0, -1); // Remainder 0 seen at index -1

        long prefixSum = 0;
        int maxLength = 0;

        for (int i = 0; i < arr.length; i++) {
            prefixSum += arr[i];
            int rem = (int) (((prefixSum % k) + k) % k);

            if (remainderFirstIndex.containsKey(rem)) {
                maxLength = Math.max(maxLength, i - remainderFirstIndex.get(rem));
            } else {
                remainderFirstIndex.put(rem, i);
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
            System.out.print("Enter K: ");
            int k = sc.nextInt();
            System.out.println("Longest subarray length divisible by " + k + ": " + longestSubarrayDivisibleByK(arr, k));
        } else {
            // Sample test case
            int[] sample = {2, 7, 6, 1, 4, 5};
            int k = 3;
            System.out.println("Sample Array: " + Arrays.toString(sample) + ", K = " + k);
            System.out.println("Longest subarray length divisible by " + k + ": " + longestSubarrayDivisibleByK(sample, k));
        }
        sc.close();
    }
}
