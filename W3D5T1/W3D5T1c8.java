import java.util.*;

public class W3D5T1c8 {
    public static int findMaxOccurring(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        int maxCount = 0;
        int result = Integer.MAX_VALUE;

        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            int val = entry.getKey();
            int count = entry.getValue();

            if (count > maxCount || (count == maxCount && val < result)) {
                maxCount = count;
                result = val;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 4, 3, 2, 4, 2};
        System.out.println(findMaxOccurring(arr));
    }
}
