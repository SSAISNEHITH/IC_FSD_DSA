import java.util.Scanner;

public class s1q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter monthly salary (₹): ");
        double monthlySalary = sc.nextDouble();
        System.out.print("Enter total working days in month: ");
        int totalWorkingDays = sc.nextInt();
        System.out.print("Enter actual days attended: ");
        int attendedDays = sc.nextInt();

        if (totalWorkingDays <= 0 || attendedDays < 0 || attendedDays > totalWorkingDays) {
            System.out.println("Invalid days entered.");
        } else {
            double perDaySalary = monthlySalary / totalWorkingDays;
            double payableSalary = perDaySalary * attendedDays;
            System.out.printf("Payable Salary: ₹%.2f%n", payableSalary);
        }
        sc.close();
    }
}
