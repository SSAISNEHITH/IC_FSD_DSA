import java.util.Scanner;
public class Swi4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1 C to F  2 F to C");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        System.out.print("Enter temperature: ");
        double t = sc.nextDouble();
        switch (choice) {
            case 1: System.out.println("Fahrenheit: " + (t * 9 / 5 + 32)); break;
            case 2: System.out.println("Celsius: " + ((t - 32) * 5 / 9)); break;
            default: System.out.println("Invalid choice");
        }
    }
}
