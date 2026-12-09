import java.util.Scanner;

public class w3d3t1c25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the array: ");
        int size = sc.nextInt();

        if (size < 2) {
            System.out.println("Array must have at least 2 elements.");
            return;
        }

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element: ");
            arr[i] = sc.nextInt();
        }

        int minElement = arr[0];
        int maxDiff = arr[1] - arr[0];

        for (int i = 1; i < size; i++) {
            if (arr[i] - minElement > maxDiff) {
                maxDiff = arr[i] - minElement;
            }
            if (arr[i] < minElement) {
                minElement = arr[i];
            }
        }

        System.out.println("Output: " + maxDiff);
        sc.close();
    }
    // Time Complexity: O(n)
    // Space Complexity: O(1)
}