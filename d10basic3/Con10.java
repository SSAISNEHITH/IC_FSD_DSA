import java.util.Scanner;
public class Con10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        if (n % 5 == 0 && n % 11 == 0) System.out.println("Divisible");
        else System.out.println("Not divisible");
    }
}
