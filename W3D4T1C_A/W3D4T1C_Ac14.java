import java.util.Scanner;

public class W3D4T1C_Ac14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take array size and elements from user
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Suffix sum logic
        int[] sarr = new int[n];
        sarr[n - 1] = arr[n - 1];
        int s_max = sarr[n - 1]; // Initialized to sarr[n - 1] so the last element is included

        for (int i = n - 2; i >= 0; i--) {
            sarr[i] = sarr[i + 1] + arr[i];
            if (s_max < sarr[i]) {
                s_max = sarr[i];
            }
        }

        System.out.println("Maximum Suffix sum = " + s_max);
        sc.close();
    }
}