import java.util.HashMap;
import java.util.Scanner;

public class p10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashMap<Integer, Integer> freq = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            freq.put(val, freq.getOrDefault(val, 0) + 1);
        }
        int q = sc.nextInt();
        for (int k = 0; k < q; k++) {
            int target = sc.nextInt();
            System.out.println(freq.getOrDefault(target, 0));
        }
    }
}
