import java.util.Scanner;

public class bf27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int greater = a > b ? a : b;
        int lcm = greater;
        while (true) {
            if (lcm % a == 0 && lcm % b == 0) {
                System.out.println(lcm);
                break;
            }
            lcm++;
        }
    }
}
