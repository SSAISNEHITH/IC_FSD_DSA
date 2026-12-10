import java.util.*;

/**
 * 12. Find Union of Two Arrays:
 * Given two arrays, create a new array containing all distinct elements from both arrays.
 * Time Complexity: O(N + M)
 * Space Complexity: O(N + M)
 */
public class FindUnionOfTwoArrays {
    public static int[] findUnion(int[] arr1, int[] arr2) {
        Set<Integer> unionSet = new LinkedHashSet<>();
        for (int num : arr1) {
            unionSet.add(num);
        }
        for (int num : arr2) {
            unionSet.add(num);
        }

        int[] result = new int[unionSet.size()];
        int idx = 0;
        for (int num : unionSet) {
            result[idx++] = num;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 2, 3, 4};
        int[] arr2 = {3, 4, 4, 5, 6};
        System.out.println("Array 1: " + Arrays.toString(arr1));
        System.out.println("Array 2: " + Arrays.toString(arr2));
        System.out.println("Union (Distinct): " + Arrays.toString(findUnion(arr1, arr2)));
    }
}
