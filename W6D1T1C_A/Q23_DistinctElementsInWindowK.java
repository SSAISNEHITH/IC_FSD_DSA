import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Q23_DistinctElementsInWindowK {
    public static List<Integer> countDistinct(int[] arr, int k) {
        List<Integer> result = new ArrayList<>();
        if (arr.length < k || k <= 0) return result;
        Map<Integer, Integer> freq = new HashMap<>();
        for (int i = 0; i < k; i++) {
            freq.put(arr[i], freq.getOrDefault(arr[i], 0) + 1);
        }
        result.add(freq.size());
        for (int i = k; i < arr.length; i++) {
            int outElem = arr[i - k];
            if (freq.get(outElem) == 1) {
                freq.remove(outElem);
            } else {
                freq.put(outElem, freq.get(outElem) - 1);
            }
            freq.put(arr[i], freq.getOrDefault(arr[i], 0) + 1);
            result.add(freq.size());
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        int k = sc.nextInt();
        System.out.println(countDistinct(arr, k));
        sc.close();
    }
}
