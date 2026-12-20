import java.util.*;

public class Q3_FirstNegativeInWindow {
    // 3. Find the first negative number in every window of size K. (0 if none exists)
    public static List<Integer> firstNegativeInEveryWindow(int[] nums, int k) {
        List<Integer> result = new ArrayList<>();
        if (nums == null || nums.length < k || k <= 0) {
            return result;
        }

        Deque<Integer> negIndices = new ArrayDeque<>();

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < 0) {
                negIndices.offerLast(i);
            }

            // Remove indices that are out of the current window
            while (!negIndices.isEmpty() && negIndices.peekFirst() <= i - k) {
                negIndices.pollFirst();
            }

            // Record answer once the first window of size K is reached
            if (i >= k - 1) {
                result.add(negIndices.isEmpty() ? 0 : nums[negIndices.peekFirst()]);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {12, -1, -7, 8, -15, 30, 16, 28};
        int k = 3;
        System.out.println("Input: " + Arrays.toString(arr) + ", K = " + k);
        System.out.println("First Negative in each window: " + firstNegativeInEveryWindow(arr, k));
    }
}
