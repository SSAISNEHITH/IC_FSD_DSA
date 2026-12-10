import java.util.Scanner;

public class W3D4T1C_Ac12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int overallSum = 0;
        for (int v : arr) {
            overallSum += v;
        }

        int leftSum = 0;
        int rightSum = 0;

        if (n > 0) {
            rightSum = overallSum - arr[0];
            System.out.println("For index 0 leftsum = " + leftSum + " rightsum = " + rightSum);
        }

        for (int i = 1; i < n; i++) {
            leftSum += arr[i - 1];
            rightSum = overallSum - leftSum - arr[i];
            System.out.println("For index " + i + " leftsum = " + leftSum + " rightsum = " + rightSum);
        }

        sc.close();
    }
}