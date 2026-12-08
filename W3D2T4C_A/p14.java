import java.util.HashSet;
import java.util.Scanner;

public class p14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < n; i++) {
            set.add(sc.nextInt());
        }
        int m = sc.nextInt();
        for (int i = 0; i < m; i++) {
            int val = sc.nextInt();
            if (set.contains(val)) {
                System.out.print(val + " ");
                set.remove(val);
            }
        }
    }
}
