import java.util.Scanner;
public class basicsb3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter bill: ");
        double bill = sc.nextDouble();
        System.out.print("Enter people: ");
        int people = sc.nextInt();
        System.out.println("Each person: " + bill / people);
    }
}
