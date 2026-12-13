import java.util.Scanner;

public class s8q4 {
    public static int maxDifference(int[] arr) {
        if (arr == null || arr.length < 2) {
            return 0;
        }

        int minElement = arr[0];
        int maxDiff = 0;

        for (int j = 1; j < arr.length; j++) {
            if (arr[j] - minElement > maxDiff) {
                maxDiff = arr[j] - minElement;
            }
            if (arr[j] < minElement) {
                minElement = arr[j];
            }
        }

        return maxDiff;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(maxDifference(arr));
        sc.close();
    }
}
