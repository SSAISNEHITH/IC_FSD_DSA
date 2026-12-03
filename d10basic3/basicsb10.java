import java.util.Scanner;
public class basicsb10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 5 marks: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int e = sc.nextInt();
        int total = a + b + c + d + e;
        System.out.println("Total: " + total);
        System.out.println("Percentage: " + total / 5.0);
    }
}
