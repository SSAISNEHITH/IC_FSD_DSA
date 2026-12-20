// 6. Find the maximum sum of three non-overlapping subarrays of size K.
import java.util.Scanner;

public class advq6 {
    public static int maxSumThreeSubarraysOfSizeK(int[] arr, int k) {
        int n = arr.length;
        if (3 * k > n || k <= 0) {
            throw new IllegalArgumentException("Array size must be at least 3 * K");
        }

        int numWindows = n - k + 1;
        int[] windowSum = new int[numWindows];
        int currSum = 0;
        for (int i = 0; i < n; i++) {
            currSum += arr[i];
            if (i >= k) {
                currSum -= arr[i - k];
            }
            if (i >= k - 1) {
                windowSum[i - k + 1] = currSum;
            }
        }

        // leftBest[i]: index of maximum windowSum in [0..i]
        int[] leftBest = new int[numWindows];
        int bestIdx = 0;
        for (int i = 0; i < numWindows; i++) {
            if (windowSum[i] > windowSum[bestIdx]) {
                bestIdx = i;
            }
            leftBest[i] = bestIdx;
        }

        // rightBest[i]: index of maximum windowSum in [i..numWindows-1]
        int[] rightBest = new int[numWindows];
        bestIdx = numWindows - 1;
        for (int i = numWindows - 1; i >= 0; i--) {
            if (windowSum[i] >= windowSum[bestIdx]) {
                bestIdx = i;
            }
            rightBest[i] = bestIdx;
        }

        // Fix the middle window at index mid, pick best non-overlapping left (<= mid - k) and right (>= mid + k)
        int maxTotal = Integer.MIN_VALUE;
        for (int mid = k; mid < numWindows - k; mid++) {
            int l = leftBest[mid - k];
            int r = rightBest[mid + k];
            int total = windowSum[l] + windowSum[mid] + windowSum[r];
            maxTotal = Math.max(maxTotal, total);
        }

        return maxTotal;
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

        System.out.println("Maximum sum of three non-overlapping subarrays of size K: "
                + maxSumThreeSubarraysOfSizeK(arr, k));
        sc.close();
    }
}
