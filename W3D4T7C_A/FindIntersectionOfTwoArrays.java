import java.util.*;

/**
 * 13. Find Intersection of Two Arrays:
 * Find the common distinct elements between two arrays.
 * Time Complexity: O(N + M)
 * Space Complexity: O(N)
 */
public class FindIntersectionOfTwoArrays {
    public static int[] findIntersection(int[] arr1, int[] arr2) {
        Set<Integer> set1 = new HashSet<>();
        for (int num : arr1) {
            set1.add(num);
        }

        List<Integer> intersectionList = new ArrayList<>();
        for (int num : arr2) {
            if (set1.contains(num)) {
                intersectionList.add(num);
                set1.remove(num); // Ensure each common element is added only once
            }
        }

        int[] result = new int[intersectionList.size()];
        for (int i = 0; i < intersectionList.size(); i++) {
            result[i] = intersectionList.get(i);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 2, 3, 4};
        int[] arr2 = {2, 2, 3, 5};
        System.out.println("Array 1: " + Arrays.toString(arr1));
        System.out.println("Array 2: " + Arrays.toString(arr2));
        System.out.println("Intersection (Distinct Common): " + Arrays.toString(findIntersection(arr1, arr2)));
    }
}
