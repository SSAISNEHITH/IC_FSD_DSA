// 4. Find the maximum sum of a subarray where no two adjacent elements are selected.
// (Maximum sum non-adjacent subsequence within a contiguous range / House Robber variant;
// handles all-negative arrays by returning the single largest element.)
import java.util.Scanner;

public class advq4 {
    public static int maxNonAdjacentSum(int[] arr) {
        int n = arr.length;
        if (n == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }

        int maxElement = arr[0];
        int incl = Math.max(0, arr[0]); // max sum including current element (if positive)
        int excl = 0;                   // max sum excluding current element

        for (int i = 1; i < n; i++) {
            maxElement = Math.max(maxElement, arr[i]);
            int newExcl = Math.max(incl, excl);
            incl = excl + Math.max(0, arr[i]);
            excl = newExcl;
        }

        int best = Math.max(incl, excl);
        // If all elements are <= 0, return the maximum single element
        return (maxElement <= 0) ? maxElement : best;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " Elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Maximum non-adjacent sum: " + maxNonAdjacentSum(arr));
        sc.close();
    }
}
