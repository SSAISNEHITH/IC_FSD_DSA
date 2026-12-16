import java.util.Scanner;

public class W4D2T8C_A7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size=");
        int s = sc.nextInt();
        int[] arr = new int[s];

        System.out.println("Enter Elements=");
        for (int i = 0; i < s; i++) {
            arr[i] = sc.nextInt();
        }

        int maxSum = Integer.MIN_VALUE;
        int startIdx = 0;
        int endIdx = 0;

        for (int i = 0; i < s; i++) {
            int sum = 0;
            for (int j = i; j < s; j++) {
                sum += arr[j];
                if (sum > maxSum) {
                    maxSum = sum;
                    startIdx = i;
                    endIdx = j;
                }
            }
        }

        System.out.println("Maximum sum = " + maxSum);
        System.out.println("Start index = " + startIdx + ", End index = " + endIdx);
        sc.close();
    }
}
