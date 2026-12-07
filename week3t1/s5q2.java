import java.util.Scanner;

public class s5q2 {
    static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size (N): ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        System.out.print("Enter K (left rotation positions): ");
        int k = sc.nextInt();
        k = k % n;

        // Reversal algorithm: in-place O(1) extra space
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
        reverse(arr, 0, n - 1);

        System.out.print("Rotated Array: ");
        for (int val : arr) System.out.print(val + " ");
        System.out.println();
        sc.close();
    }
}
