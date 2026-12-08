import java.util.Scanner;

public class bf17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int diff = arr[i] - arr[j];
                if (diff < 0) {
                    diff = -diff;
                }
                if (diff == k) {
                    System.out.println("True");
                    return;
                }
            }
        }
        System.out.println("False");
    }
}
