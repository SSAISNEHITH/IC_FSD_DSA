import java.util.HashSet;
import java.util.Scanner;

public class p16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int target = sc.nextInt();
        HashSet<Integer> seen = new HashSet<>();
        for (int i = 0; i < n; i++) {
            int comp = target - arr[i];
            if (seen.contains(comp)) {
                System.out.println(comp + " " + arr[i]);
                return;
            }
            seen.add(arr[i]);
        }
        System.out.println("No pair found");
    }
}
