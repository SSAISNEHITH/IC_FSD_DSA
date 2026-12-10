import java.util.*;

public class Q22_FirstRepeatingElement {
    public static int firstRepeating(int[] arr) {
        int minIndex = -1;
        Set<Integer> seen = new HashSet<>();

        // Traverse from right to left to keep track of smallest first occurrence index
        for (int i = arr.length - 1; i >= 0; i--) {
            if (seen.contains(arr[i])) {
                minIndex = i;
            } else {
                seen.add(arr[i]);
            }
        }
        return (minIndex != -1) ? arr[minIndex] : -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int ans = firstRepeating(arr);
        if (ans != -1) {
            System.out.println("First Repeating Element: " + ans);
        } else {
            System.out.println("No repeating elements found.");
        }
        sc.close();
    }
}
