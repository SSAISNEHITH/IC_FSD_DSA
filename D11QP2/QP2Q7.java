import java.util.Scanner;

public class QP2Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = sc.nextInt();

        int[] arr = new int[size];
        int sum = 0;

        for (int i = 0; i < size; i++) {
            System.out.print("Enter element: ");
            arr[i] = sc.nextInt();
            sum = sum + arr[i];
        }

        int n = size + 1;
        int total = n * (n + 1) / 2;
        int missing = total - sum;

        System.out.println("Missing number: " + missing);
        sc.close();
    }
}
