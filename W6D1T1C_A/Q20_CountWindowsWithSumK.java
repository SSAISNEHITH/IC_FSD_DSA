import java.util.Scanner;

public class Q20_CountWindowsWithSumK {
    public static int countWindows(int[] arr, int windowSize, int targetSum) {
        if (arr.length < windowSize || windowSize <= 0) return 0;
        int windowSum = 0, count = 0;
        for (int i = 0; i < windowSize; i++) {
            windowSum += arr[i];
        }
        if (windowSum == targetSum) count++;
        for (int i = windowSize; i < arr.length; i++) {
            windowSum += arr[i] - arr[i - windowSize];
            if (windowSum == targetSum) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        int windowSize = sc.nextInt();
        int targetSum = sc.nextInt();
        System.out.println(countWindows(arr, windowSize, targetSum));
        sc.close();
    }
}
