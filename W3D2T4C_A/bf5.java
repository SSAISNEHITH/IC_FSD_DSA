import java.util.Scanner;

public class bf5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = n;
        int[] digits = new int[20];
        int count = 0;
        while (temp > 0) {
            digits[count] = temp % 10;
            count++;
            temp = temp / 10;
        }
        int sum = 0;
        for (int i = 0; i < count; i++) {
            int p = 1;
            for (int j = 0; j < count; j++) {
                p = p * digits[i];
            }
            sum = sum + p;
        }
        if (sum == n) {
            System.out.println("Armstrong");
        } else {
            System.out.println("Not Armstrong");
        }
    }
}
