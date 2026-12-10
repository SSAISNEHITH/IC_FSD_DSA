import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class W3D4T4C_AC15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Set<Integer> unique = new LinkedHashSet<>();

        for (int i = 0; i < n; i++) {
            unique.add(sc.nextInt());
        }

        for (int num : unique) {
            System.out.print(num + " ");
        }
    }
}
