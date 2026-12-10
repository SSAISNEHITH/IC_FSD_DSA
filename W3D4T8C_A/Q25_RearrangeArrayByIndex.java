import java.util.*;

public class Q25_RearrangeArrayByIndex {
    // Given arr[] where each element represents a target index (0 to n-1),
    // rearrange so that arr[i] becomes j if arr[j] == i (i.e., placed at its specified index)
    public static void rearrange(int[] arr) {
        int n = arr.length;
        // Encode both old and new values at each index using modulo arithmetic
        for (int i = 0; i < n; i++) {
            int targetIdx = arr[i] % n;
            arr[targetIdx] += i * n;
        }
        for (int i = 0; i < n; i++) {
            arr[i] = arr[i] / n;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter permutation elements (0 to " + (n - 1) + "):");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        rearrange(arr);
        System.out.println("Rearranged Array:");
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
        sc.close();
    }
}
