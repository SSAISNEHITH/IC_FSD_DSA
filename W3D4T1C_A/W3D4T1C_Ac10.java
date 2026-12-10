import java.util.Scanner;

public class W3D4T1C_Ac10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of the array=");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] parr = new int[n];
        parr[0] = arr[0];
        for (int i = 1; i < n; i++) {
            parr[i] = parr[i - 1] + arr[i];
        }

        int psum = parr[n - 1];
        int eqIndex = -1;

        for (int i = 0; i < n; i++) {
            int leftSum = parr[i] - arr[i];
            int rightSum = psum - parr[i];

            if (leftSum == rightSum) {
                eqIndex = i;
                break;
            }
        }

        System.out.println(eqIndex);
    }
}