import java.util.Scanner;

public class s6q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        int totalSum = 0;
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            totalSum += arr[i];
        }
        
        int leftSum = 0;
        int eqIndex = -1;
        
        for (int i = 0; i < n; i++) {
            totalSum -= arr[i]; // Now totalSum is rightSum
            if (leftSum == totalSum) {
                eqIndex = i;
                break;
            }
            leftSum += arr[i];
        }
        
        System.out.println(eqIndex);
        sc.close();
    }
}
