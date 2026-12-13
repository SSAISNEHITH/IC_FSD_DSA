import java.util.Scanner;

public class s7q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] M = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                M[i][j] = sc.nextInt();
            }
        }
        
        int left = 0, right = n - 1;
        while (left < right) {
            if (M[left][right] == 1) {
                left++;
            } else {
                right--;
            }
        }
        
        int candidate = left;
        for (int i = 0; i < n; i++) {
            if (i != candidate) {
                if (M[candidate][i] == 1 || M[i][candidate] == 0) {
                    System.out.println("No Celebrity");
                    sc.close();
                    return;
                }
            }
        }
        
        System.out.println("Celebrity = " + candidate);
        sc.close();
    }
}
