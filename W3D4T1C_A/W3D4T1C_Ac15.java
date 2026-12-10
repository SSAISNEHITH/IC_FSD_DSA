import java.util.Scanner;

public class W3D4T1C_Ac15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take array from user
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int overallSum = 0;
        for (int i = 0; i < n; i++) {
            overallSum += arr[i];
        }

        int difps = Integer.MAX_VALUE;
        int index_of_difps = -1;
        int leftSum = 0;

        for (int i = 0; i < n; i++) {
            int rightSum = overallSum - leftSum - arr[i];
            int diff = Math.abs(leftSum - rightSum);

            if (diff < difps) {
                difps = diff;
                index_of_difps = i;
            }

            leftSum += arr[i];
        }

        System.out.println("Index with minimum prefix-suffix difference: " + index_of_difps);
        sc.close();
    }
}