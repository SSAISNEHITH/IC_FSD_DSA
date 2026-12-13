import java.util.Scanner;

public class s5q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter difference: ");
        int diff = sc.nextInt();

        System.out.print("Pairs: ");
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (Math.abs(arr[i] - arr[j]) == diff) {
                    if (arr[i] < arr[j]) {
                        System.out.print("(" + arr[i] + "," + arr[j] + ") ");
                    } else {
                        System.out.print("(" + arr[j] + "," + arr[i] + ") ");
                    }
                }
            }
        }
        System.out.println();
        sc.close();
    }
}
