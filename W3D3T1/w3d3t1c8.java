import java.util.Scanner;

public class w3d3t1c8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of the array=");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int pos = 0, neg = 0, zero = 0;
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter element=");
            arr[i] = sc.nextInt();
            if (arr[i] > 0) {
                pos++;
            } else if (arr[i] < 0) {
                neg++;
            } else {
                zero++;
            }
        }
        System.out.println("Positive = " + pos);
        System.out.println("Negative = " + neg);
        System.out.println("Zero = " + zero);
        // time complexity = O(n)
        // space complexity = O(n)
    }
}