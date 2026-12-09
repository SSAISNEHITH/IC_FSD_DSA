import java.util.Scanner;

public class w3d3t1c23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element: ");
            arr[i] = sc.nextInt();
        }

        int[] result = new int[size];
        int index = 0;

        for (int num : arr) {
            if (num % 2 == 0) {
                result[index++] = num;
            }
        }

        for (int num : arr) {
            if (num % 2 != 0) {
                result[index++] = num;
            }
        }

        System.out.println("Output:");
        for (int num : result) {
            System.out.print(num + " ");
        }
        sc.close();
    }
    // Time Complexity: O(n)
    // Space Complexity: O(n)
}