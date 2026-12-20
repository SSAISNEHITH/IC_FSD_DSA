import java.util.*;

/**
 * 1. Find the number of subarrays having an equal number of even and odd elements.
 * Approach: Replace even numbers with +1 and odd numbers with -1.
 * The problem reduces to finding the number of subarrays with sum = 0 using Prefix Sum + HashMap.
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class Q1_EqualEvenOddSubarrays {

    public static long countEqualEvenOddSubarrays(int[] arr) {
        Map<Integer, Integer> prefixSumCount = new HashMap<>();
        prefixSumCount.put(0, 1); // Base case: prefix sum 0 occurs once

        int prefixSum = 0;
        long count = 0;

        for (int num : arr) {
            // Treat even as +1 and odd as -1
            prefixSum += (num % 2 == 0) ? 1 : -1;

            if (prefixSumCount.containsKey(prefixSum)) {
                count += prefixSumCount.get(prefixSum);
            }
            prefixSumCount.put(prefixSum, prefixSumCount.getOrDefault(prefixSum, 0) + 1);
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
            System.out.println("Number of subarrays with equal even and odd elements: " + countEqualEvenOddSubarrays(arr));
        } else {
            // Sample test case
            int[] sample = {1, 2, 3, 4};
            System.out.println("Sample Array: " + Arrays.toString(sample));
            System.out.println("Number of subarrays with equal even and odd elements: " + countEqualEvenOddSubarrays(sample));
        }
        sc.close();
    }
}
