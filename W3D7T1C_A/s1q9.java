import java.util.Arrays;
import java.util.Scanner;

public class s1q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int target = sc.nextInt();

        int start = 0, currentSum = 0;
        boolean found = false;

        for (int end = 0; end < n; end++) {
            currentSum += arr[end];

            while (currentSum > target && start < end) {
                currentSum -= arr[start];
                start++;
            }

            if (currentSum == target) {
                int[] result = Arrays.copyOfRange(arr, start, end + 1);
                System.out.println(Arrays.toString(result));
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No subarray found");
        }
    }
}