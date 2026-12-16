import java.util.Scanner;

public class W4D2T8C_A9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size=");
        int s = sc.nextInt();
        int[] arr = new int[s];

        System.out.println("Enter Elements=");
        for (int i = 0; i < s; i++) {
            arr[i] = sc.nextInt();
        }

        int maxLen = 0;

        for (int i = 0; i < s; i++) {
            int len = 0;
            for (int j = i; j < s; j++) {
                if (arr[j] < 0) {
                    len++;
                    if (len > maxLen) {
                        maxLen = len;
                    }
                } else {
                    break;
                }
            }
        }

        System.out.println("Longest subarray with only negative elements length = " + maxLen);
        sc.close();
    }
}
