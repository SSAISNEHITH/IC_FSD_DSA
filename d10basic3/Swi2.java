import java.util.Scanner;
public class Swi2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1 Circle  2 Rectangle  3 Triangle");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                System.out.print("Enter radius: ");
                double r = sc.nextDouble();
                System.out.println("Area: " + 3.14 * r * r); break;
            case 2:
                System.out.print("Enter length and width: ");
                double l = sc.nextDouble();
                double w = sc.nextDouble();
                System.out.println("Area: " + l * w); break;
            case 3:
                System.out.print("Enter base and height: ");
                double b = sc.nextDouble();
                double h = sc.nextDouble();
                System.out.println("Area: " + b * h / 2); break;
            default:
                System.out.println("Invalid choice");
        }
    }
}
