import java.util.Scanner;

public class QP3Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element: ");
            arr[i] = sc.nextInt();
        }

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (arr[i] > largest) {
                second = largest;
                largest = arr[i];
                found = true;
            } else if (arr[i] < largest && arr[i] > second) {
                second = arr[i];
                found = true;
            }
        }

        if (found && second != Integer.MIN_VALUE) {
            System.out.println("Second largest: " + second);
        } else {
            System.out.println("Second largest distinct element not found");
        }

        sc.close();
    }
}
