import java.util.*;

public class s6q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        Integer[] arr = new Integer[n];
        
        Map<Integer, Integer> freq = new HashMap<>();
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            freq.put(arr[i], freq.getOrDefault(arr[i], 0) + 1);
        }
        
        Arrays.sort(arr, (a, b) -> {
            int f1 = freq.get(a);
            int f2 = freq.get(b);
            if (f1 != f2) {
                return f1 - f2; // Ascending frequency
            }
            return a - b; // Ascending value if frequency is same
        });
        
        System.out.println(Arrays.toString(arr));
        sc.close();
    }
}
