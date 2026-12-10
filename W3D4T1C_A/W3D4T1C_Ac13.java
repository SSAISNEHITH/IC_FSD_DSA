import java.util.Scanner;

public class W3D4T1C_Ac13 {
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

        // Prefix sum logic
        int[] parr = new int[n];
        parr[0] = arr[0];
        int p_max = parr[0]; // Initialized to parr[0] so the first element is also considered

        for (int i = 1; i < n; i++) {
            parr[i] = parr[i - 1] + arr[i];
            if (p_max < parr[i]) {
                p_max = parr[i];
            }
        }

        System.out.println("Maximum Prefix sum = " + p_max);
        sc.close();
    }
}