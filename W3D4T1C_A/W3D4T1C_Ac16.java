import java.util.Scanner;
public class W3D4T1C_Ac16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int overallSum = 0;
        for (int i = 0; i < n; i++) {
            overallSum += arr[i];
        }

        boolean canSplit = false;
        int psum = 0;

        // Loop only up to n - 2 so both left and right parts stay non-empty
        for (int i = 0; i < n - 1; i++) {
            psum += arr[i];
            int ssum = overallSum - psum;

            if (psum == ssum) {
                canSplit = true;
                break;
            }
        }

        if (canSplit) {
            System.out.println("Yes, the array can be split into two equal sum parts.");
        } else {
            System.out.println("No, the array cannot be split into two equal sum parts.");
        }

        sc.close();
    }
}