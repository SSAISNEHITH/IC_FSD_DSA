// 2. Find the maximum sum of a subarray containing no more than K elements.
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class advq2 {
    public static int maxSumAtMostK(int[] arr, int k) {
        int n = arr.length;
        if (n == 0 || k <= 0) {
            throw new IllegalArgumentException("Invalid array size or K");
        }
        k = Math.min(k, n);

        // Prefix sums: prefix[i] = sum of arr[0..i-1]
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }

        // Monotonic increasing deque storing indices of prefix sums
        // We want max(prefix[i] - prefix[j]) where 1 <= i - j <= k
        Deque<Integer> dq = new ArrayDeque<>();
        dq.offerLast(0);
        long maxSum = Long.MIN_VALUE;

        for (int i = 1; i <= n; i++) {
            while (!dq.isEmpty() && dq.peekFirst() < i - k) {
                dq.pollFirst();
            }

            if (!dq.isEmpty()) {
                maxSum = Math.max(maxSum, prefix[i] - prefix[dq.peekFirst()]);
            }

            while (!dq.isEmpty() && prefix[dq.peekLast()] >= prefix[i]) {
                dq.pollLast();
            }
            dq.offerLast(i);
        }

        return (int) maxSum;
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
        System.out.print("Enter K: ");
        int k = sc.nextInt();

        System.out.println("Maximum sum (at most K elements): " + maxSumAtMostK(arr, k));
        sc.close();
    }
}
