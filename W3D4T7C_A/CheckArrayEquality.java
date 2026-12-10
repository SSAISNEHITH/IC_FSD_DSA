import java.util.Arrays;

/**
 * 15. Check Array Equality:
 * Given two arrays, check whether both arrays contain the same elements in the same order.
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */
public class CheckArrayEquality {
    public static boolean areArraysEqual(int[] arr1, int[] arr2) {
        if (arr1 == arr2) return true;
        if (arr1 == null || arr2 == null || arr1.length != arr2.length) {
            return false;
        }

        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] a1 = {10, 20, 30, 40};
        int[] a2 = {10, 20, 30, 40};
        int[] a3 = {10, 30, 20, 40};
        System.out.println(Arrays.toString(a1) + " == " + Arrays.toString(a2) + ": " + areArraysEqual(a1, a2));
        System.out.println(Arrays.toString(a1) + " == " + Arrays.toString(a3) + ": " + areArraysEqual(a1, a3));
    }
}
