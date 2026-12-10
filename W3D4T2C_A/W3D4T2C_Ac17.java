import java.util.HashMap;
import java.util.Scanner;

public class W3D4T2C_Ac17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter K value: ");
        int k = sc.nextInt();

        HashMap<Integer, Integer> map = new HashMap<>();
        
        map .put(0, 1);
        int currentPrefixSum = 0;
        int totalSubarrays = 0;

        for (int i = 0; i < n; i++) {
            currentPrefixSum += arr[i];
            int neededSum = currentPrefixSum - k;
            if (map .containsKey(neededSum)) {
                totalSubarrays += map .get(neededSum);
            }

            map .put(currentPrefixSum, map .getOrDefault(currentPrefixSum, 0) + 1);
        }

        // 4. Print the final count
        System.out.println("Number of continuous subarrays with sum " + k + ": " + totalSubarrays);
        
        sc.close();
    }
}