import java.util.Arrays;

/**
 * 10. Right Rotate Array by K Positions:
 * Rotate an array to the right by K positions using the reversal technique.
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */
public class RightRotateArray {
    public static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void rightRotate(int[] arr, int k) {
        int n = arr.length;
        if (n == 0) return;
        k = k % n; // Handle cases where k >= n

        // Step 1: Reverse the entire array
        reverse(arr, 0, n - 1);
        // Step 2: Reverse the first k elements
        reverse(arr, 0, k - 1);
        // Step 3: Reverse the remaining n - k elements
        reverse(arr, k, n - 1);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        System.out.println("Original Array: " + Arrays.toString(arr));
        rightRotate(arr, k);
        System.out.println("Right Rotated by " + k + ": " + Arrays.toString(arr));
    }
}
