import java.util.Scanner;

public class s5q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students (N): ");
        int n = sc.nextInt();

        String[] names = new String[n];
        double[] marks = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter name of student " + (i + 1) + ": ");
            names[i] = sc.next();
            System.out.print("Enter marks of " + names[i] + ": ");
            marks[i] = sc.nextDouble();
        }

        // Bubble sort descending without built-in sorting
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (marks[j] < marks[j + 1]) {
                    double tempMark = marks[j];
                    marks[j] = marks[j + 1];
                    marks[j + 1] = tempMark;

                    String tempName = names[j];
                    names[j] = names[j + 1];
                    names[j + 1] = tempName;
                }
            }
        }

        System.out.println("
--- Rank List ---");
        int rank = 1;
        for (int i = 0; i < n; i++) {
            if (i > 0 && marks[i] < marks[i - 1]) {
                rank = i + 1;
            }
            System.out.println("Rank " + rank + ": " + names[i] + " (" + marks[i] + ")");
        }

        System.out.println("
--- Top Three Students ---");
        int limit = Math.min(3, n);
        for (int i = 0; i < limit; i++) {
            System.out.println((i + 1) + ". " + names[i] + " - " + marks[i]);
        }
        sc.close();
    }
}
