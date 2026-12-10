import java.util.*;

public class Q23_FirstNonRepeatingElement {
    public static Integer firstNonRepeating(int[] arr) {
        Map<Integer, Integer> freqMap = new LinkedHashMap<>();
        for (int num : arr) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        return null;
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
        Integer ans = firstNonRepeating(arr);
        if (ans != null) {
            System.out.println("First Non-Repeating Element: " + ans);
        } else {
            System.out.println("No non-repeating element found.");
        }
        sc.close();
    }
}
