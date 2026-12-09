import java.util.HashSet;
import java.util.Scanner;

public class w3d3t1c24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element: ");
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter Target: ");
        int target = sc.nextInt();

        HashSet<Integer> seen = new HashSet<>();
        boolean found = false;

        for (int num : arr) {
            int complement = target - num;
            if (seen.contains(complement)) {
                System.out.println("Output: " + complement + ", " + num);
                found = true;
                break;
            }
            seen.add(num);
        }

        if (!found) {
            System.out.println("No pair found.");
        }
        sc.close();
    }
    // Time Complexity: O(n)
    // Space Complexity: O(n)
}