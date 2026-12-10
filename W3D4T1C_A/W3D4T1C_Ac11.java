import java.util.Arrays;
import java.util.Scanner;

public class W3D4T1C_Ac11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // 1. Inclusive Prefix Product Array
        int[] parr = new int[n];
        parr[0] = arr[0];
        for (int i = 1; i < n; i++) {
            parr[i] = parr[i - 1] * arr[i];
        }

        // 2. Inclusive Suffix Product Array
        int[] sarr = new int[n];
        sarr[n - 1] = arr[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            sarr[i] = sarr[i + 1] * arr[i];
        }

        // 3. Combine to get Product Except Self
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? 1 : parr[i - 1];
            int right = (i == n - 1) ? 1 : sarr[i + 1];
            result[i] = left * right;
        }

        System.out.println("Product of Array Except Self: " + Arrays.toString(result));

        sc.close();
    }
}