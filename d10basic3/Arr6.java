import java.util.Scanner;
public class Arr6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        System.out.print("Enter search: ");
        int key = sc.nextInt(), found = -1;
        for (int i = 0; i < n; i++) if (a[i] == key) found = i;
        if (found >= 0) System.out.println("Index: " + found);
        else System.out.println("Not found");
    }
}
