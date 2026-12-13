import java.util.Scanner;

public class s6q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        int maxProd = arr[0];
        int currMax = arr[0];
        int currMin = arr[0];
        
        for (int i = 1; i < n; i++) {
            if (arr[i] < 0) {
                int temp = currMax;
                currMax = currMin;
                currMin = temp;
            }
            
            currMax = Math.max(arr[i], currMax * arr[i]);
            currMin = Math.min(arr[i], currMin * arr[i]);
            
            maxProd = Math.max(maxProd, currMax);
        }
        
        System.out.println(maxProd);
        sc.close();
    }
}
