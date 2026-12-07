import java.util.Scanner;

public class s1q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] units = new double[6];
        double total = 0;
        int maxMonth = 0;

        for (int i = 0; i < 6; i++) {
            System.out.print("Enter electricity units consumed in Month " + (i + 1) + ": ");
            units[i] = sc.nextDouble();
            total += units[i];
            if (units[i] > units[maxMonth]) {
                maxMonth = i;
            }
        }

        double average = total / 6.0;
        System.out.printf("Total Consumption: %.2f units%n", total);
        System.out.printf("Average Monthly Consumption: %.2f units%n", average);
        System.out.println("Highest Consumption Month: Month " + (maxMonth + 1) + " (" + units[maxMonth] + " units)");
        sc.close();
    }
}
