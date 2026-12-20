import java.util.*;

/**
 * 5. Find the number of subarrays whose XOR is equal to K.
 * Approach: Let XR be the prefix XOR up to index i.
 * If a previous prefix XOR is X such that X ^ K = XR, then X = XR ^ K.
 * Count frequencies of prefix XORs using a HashMap.
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class Q5_SubarraysWithXorK {

    public static long countSubarraysWithXorK(int[] arr, int k) {
        Map<Integer, Integer> xorFreq = new HashMap<>();
        xorFreq.put(0, 1); // Base case: prefix XOR 0 occurs once

        int prefixXor = 0;
        long count = 0;

        for (int num : arr) {
            prefixXor ^= num;
            int target = prefixXor ^ k;

            if (xorFreq.containsKey(target)) {
                count += xorFreq.get(target);
            }
            xorFreq.put(prefixXor, xorFreq.getOrDefault(prefixXor, 0) + 1);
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
            System.out.print("Enter K: ");
            int k = sc.nextInt();
            System.out.println("Number of subarrays with XOR equal to " + k + ": " + countSubarraysWithXorK(arr, k));
        } else {
            // Sample test case
            int[] sample = {4, 2, 2, 6, 4};
            int k = 6;
            System.out.println("Sample Array: " + Arrays.toString(sample) + ", K = " + k);
            System.out.println("Number of subarrays with XOR equal to " + k + ": " + countSubarraysWithXorK(sample, k));
        }
        sc.close();
    }
}
