import java.util.HashSet;

public class FindDuplicates {
    public static void printDuplicates(int[] arr) {
        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> printed = new HashSet<>();
        for (int num : arr) {
            if (!seen.add(num) && printed.add(num)) {
                System.out.print(num + " ");
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 4, 2, 2, 3};
        printDuplicates(arr);
    }
}
