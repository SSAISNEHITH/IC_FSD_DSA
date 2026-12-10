import java.util.Scanner;

public class W3D4T3C_Ac7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (arr[i] == k) {
                found = true;
                break;
            }
        }
        System.out.println(found ? "Found" : "Not Found");
        sc.close();
    }
}
