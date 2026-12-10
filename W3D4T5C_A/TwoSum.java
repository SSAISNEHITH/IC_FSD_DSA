import java.util.HashSet;

public class TwoSum {
    public static void findPair(int[] arr, int k) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : arr) {
            int complement = k - num;
            if (set.contains(complement)) {
                System.out.println(complement + ", " + num);
                return;
            }
            set.add(num);
        }
        System.out.println("No pair found");
    }

    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        findPair(arr, 9);
    }
}
