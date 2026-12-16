import java.util.Scanner;

public class W4D2T1C_A7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the array = ");
        int size = sc.nextInt();

        if (size <= 0) {
            System.out.println("Array size must be positive.");
            sc.close();
            return;
        }

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter Element = ");
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target sum = ");
        int target = sc.nextInt();

        int minLen = Integer.MAX_VALUE;
        int bestStart = -1;
        int bestEnd = -1;

        for (int i = 0; i < size; i++) {
            int sum = 0;
            for (int j = i; j < size; j++) {
                sum += arr[j];
                if (sum > target) {
                    int currentLen = j - i + 1;
                    if (currentLen < minLen) {
                        minLen = currentLen;
                        bestStart = i;
                        bestEnd = j;
                    }
                }
            }
        }

        if (bestStart == -1) {
            System.out.println("No subarray has a sum greater than " + target);
        } else {
            System.out.println("Smallest length = " + minLen);
            System.out.print("Subarray = ");
            for (int k = bestStart; k <= bestEnd; k++) {
                System.out.print(arr[k] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}