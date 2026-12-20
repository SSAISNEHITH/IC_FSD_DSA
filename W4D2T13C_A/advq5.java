// 5. Find the maximum sum of two non-overlapping subarrays of different lengths (L and M).
import java.util.Scanner;

public class advq5 {
    private static int maxSumTwoDisjoint(int[] prefix, int n, int firstLen, int secondLen) {
        int maxFirst = Integer.MIN_VALUE;
        int result = Integer.MIN_VALUE;

        for (int i = firstLen + secondLen; i <= n; i++) {
            int firstWindowSum = prefix[i - secondLen] - prefix[i - secondLen - firstLen];
            maxFirst = Math.max(maxFirst, firstWindowSum);

            int secondWindowSum = prefix[i] - prefix[i - secondLen];
            result = Math.max(result, maxFirst + secondWindowSum);
        }
        return result;
    }

    public static int maxSumTwoNonOverlapping(int[] arr, int l, int m) {
        int n = arr.length;
        if (l + m > n || l <= 0 || m <= 0) {
            throw new IllegalArgumentException("Invalid lengths L and M for array size");
        }

        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }

        // Either subarray of length L comes before M, or M comes before L
        return Math.max(
            maxSumTwoDisjoint(prefix, n, l, m),
            maxSumTwoDisjoint(prefix, n, m, l)
        );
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
        System.out.print("Enter length L: ");
        int l = sc.nextInt();
        System.out.print("Enter length M: ");
        int m = sc.nextInt();

        System.out.println("Maximum sum of two non-overlapping subarrays: " + maxSumTwoNonOverlapping(arr, l, m));
        sc.close();
    }
}
