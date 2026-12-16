import java.util.*;

public class Q7_MaxSubarraySumOneDeletion {
    public static int maximumSumWithOneDeletion(int[] arr) {
        int n = arr.length;
        int noDelete = arr[0];
        int oneDelete = 0;
        int maxSum = arr[0];

        for (int i = 1; i < n; i++) {
            oneDelete = Math.max(noDelete, oneDelete + arr[i]);
            noDelete = Math.max(arr[i], noDelete + arr[i]);
            maxSum = Math.max(maxSum, Math.max(noDelete, oneDelete));
        }
        return maxSum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Maximum Subarray Sum (At Most One Deletion): " + maximumSumWithOneDeletion(arr));
        sc.close();
    }
}
