import java.util.Scanner;
import java.util.Arrays;

public class w3d3t1c10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of the array=");
        int n = sc.nextInt();
        int[] arr1 = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter element=");
            arr1[i] = sc.nextInt();
        }
        int[] arr2 = Arrays.copyOf(arr1, arr1.length);
        // time complexity = O(n)
        // space complexity = O(n)
    }
}


