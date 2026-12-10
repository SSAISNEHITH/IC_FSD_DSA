import java.util.*;

/**
 * 11. Find Common Elements:
 * Given two arrays, find all elements that are present in both arrays.
 * Time Complexity: O(N + M)
 * Space Complexity: O(min(N, M))
 */
public class FindCommonElements {
    public static List<Integer> findCommonElements(int[] arr1, int[] arr2) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : arr1) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        List<Integer> common = new ArrayList<>();
        for (int num : arr2) {
            if (freqMap.getOrDefault(num, 0) > 0) {
                common.add(num);
                freqMap.put(num, freqMap.get(num) - 1);
            }
        }
        return common;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 2, 3, 4, 5};
        int[] arr2 = {2, 2, 4, 6, 7};
        System.out.println("Array 1: " + Arrays.toString(arr1));
        System.out.println("Array 2: " + Arrays.toString(arr2));
        System.out.println("Common Elements: " + findCommonElements(arr1, arr2));
    }
}
