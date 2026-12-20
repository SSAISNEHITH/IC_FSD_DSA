import java.util.*;

/**
 * 3. Find the number of subarrays having the same sum as their length.
 * Mathematical reduction:
 *   sum(i..j) = j - i + 1
 *   (prefixSum[j] - prefixSum[i-1]) = j - (i - 1)
 *   (prefixSum[j] - j) = (prefixSum[i-1] - (i - 1))
 * Alternatively, subtract 1 from every element: count subarrays with sum = 0.
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class Q3_SubarraysSumEqualsLength {

    public static long countSubarraysSumEqualsLength(int[] arr) {
        Map<Long, Integer> freqMap = new HashMap<>();
        freqMap.put(0L, 1); // Base case: prefixSum - index = 0 before index 0

        long prefixSum = 0;
        long count = 0;

        for (int i = 0; i < arr.length; i++) {
            prefixSum += (arr[i] - 1); // Subtracting 1 transforms sum == length into sum == 0

            if (freqMap.containsKey(prefixSum)) {
                count += freqMap.get(prefixSum);
            }
            freqMap.put(prefixSum, freqMap.getOrDefault(prefixSum, 0) + 1);
        }
        return count;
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
            System.out.println("Number of subarrays with sum equal to length: " + countSubarraysSumEqualsLength(arr));
        } else {
            // Sample test case
            int[] sample = {1, 0, 2, 1};
            System.out.println("Sample Array: " + Arrays.toString(sample));
            System.out.println("Number of subarrays with sum equal to length: " + countSubarraysSumEqualsLength(sample));
        }
        sc.close();
    }
}
