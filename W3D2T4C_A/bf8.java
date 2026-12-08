import java.util.Scanner;

public class bf8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n - 1];
        for (int i = 0; i < n - 1; i++) {
            arr[i] = sc.nextInt();
        }
        for (int num = 1; num <= n; num++) {
            boolean found = false;
            for (int i = 0; i < n - 1; i++) {
                if (arr[i] == num) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println(num);
                return;
            }
        }
    }
}
