import java.util.Scanner;

public class w3d3t1c22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter size of the array: ");
        int size = sc.nextInt();

        if (size <= 0) {
            System.out.println("Invalid array size.");
            return;
        }

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter K (positions to right rotate): ");
        int k = sc.nextInt();

        rightRotate(arr, k);

        System.out.println("Right Rotated Array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        sc.close();
    }

    public static void rightRotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n;
        if (k < 0) {
            k += n; 
        }
        if (k == 0) return;

        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
    }

    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
    // Time Complexity: O(n) 
    // Auxiliary Space Complexity: O(1) 
}