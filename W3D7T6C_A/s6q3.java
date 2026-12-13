import java.util.Scanner;

public class s6q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        int pos = 0, neg = 0, zero = 0;
        for (int num : arr) {
            if (num > 0) {
                pos++;
            } else if (num < 0) {
                neg++;
            } else {
                zero++;
            }
        }
        
        System.out.println("Positive = " + pos + ", Negative = " + neg + ", Zero = " + zero);
        sc.close();
    }
}
