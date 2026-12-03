import java.util.Scanner;
public class Loop7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = Math.abs(sc.nextInt());
        int count = 0;
        do {
            count++;
            n /= 10;
        } while (n > 0);
        System.out.println("Digits: " + count);
    }
}
