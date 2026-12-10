import java.util.Arrays;

/**
 * 9. Left Rotate Array by K Positions:
 * Rotate an array to the left by K positions using the reversal technique.
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */
public class LeftRotateArray {
    public static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void leftRotate(int[] arr, int k) {
        int n = arr.length;
        if (n == 0) return;
        k = k % n; // Handle cases where k >= n

        // Step 1: Reverse the first k elements
        reverse(arr, 0, k - 1);
        // Step 2: Reverse the remaining n - k elements
        reverse(arr, k, n - 1);
        // Step 3: Reverse the entire array
        reverse(arr, 0, n - 1);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 2;
        System.out.println("Original Array: " + Arrays.toString(arr));
        leftRotate(arr, k);
        System.out.println("Left Rotated by " + k + ": " + Arrays.toString(arr));
    }
}
