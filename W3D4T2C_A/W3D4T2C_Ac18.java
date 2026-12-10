
import java.util.HashSet;
import java.util.Scanner;

public class W3D4T2C_Ac18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashSet<Integer> set = new HashSet<>();

        int currentPrefixSum = 0;
        boolean found = false;

        for (int i = 0; i < n; i++) {
            currentPrefixSum += arr[i];

            if (currentPrefixSum == 0 || set.contains(currentPrefixSum)) {
                found = true;
                break;
            }

            set.add(currentPrefixSum);
        }

        if (found) {
            System.out.println("Zero sum subarray exists");
        } else {
            System.out.println("Zero sum subarray does not exist");
        }

        sc.close();
    }
}
