import java.util.Scanner;

public class bf3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 0) {
            n = -n;
        }
        String s = Integer.toString(n);
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            sum = sum + (s.charAt(i) - '0');
        }
        System.out.println(sum);
    }
}
