import java.util.Scanner;

public class W4D2T8C_A2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size=");
        int s = sc.nextInt();
        int[] arr = new int[s];

        System.out.println("Enter Elements=");
        for (int i = 0; i < s; i++) {
            arr[i] = sc.nextInt();
        }

        int minSum = Integer.MAX_VALUE;

        for (int i = 0; i < s; i++) {
            int sum = 0;
            for (int j = i; j < s; j++) {
                sum += arr[j];
                if (sum < minSum) {
                    minSum = sum;
                }
            }
        }

        System.out.println("Minimum subarray sum = " + minSum);
        sc.close();
    }
}
