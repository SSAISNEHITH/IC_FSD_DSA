import java.util.Scanner;

public class bf13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int[] temp = new int[n];
        int k = 0;
        for (int i = 0; i < n; i++) {
            boolean exists = false;
            for (int j = 0; j < k; j++) {
                if (temp[j] == arr[i]) {
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                temp[k] = arr[i];
                k++;
            }
        }
        for (int i = 0; i < k; i++) {
            System.out.print(temp[i] + " ");
        }
    }
}
