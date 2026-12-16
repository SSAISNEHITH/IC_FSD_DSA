import java.util.Scanner;

public class W4D2T8C_A6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size=");
        int s = sc.nextInt();
        int[] arr = new int[s];

        System.out.println("Enter Elements=");
        for (int i = 0; i < s; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter K=");
        int k = sc.nextInt();

        if (k <= 0 || k > s) {
            System.out.println("Invalid K");
            sc.close();
            return;
        }

        int minSum = Integer.MAX_VALUE;

        for (int i = 0; i <= s - k; i++) {
            int sum = 0;
            for (int j = i; j < i + k; j++) {
                sum += arr[j];
            }
            if (sum < minSum) {
                minSum = sum;
            }
        }

        System.out.println("Minimum sum of subarray of size " + k + " = " + minSum);
        sc.close();
    }
}
