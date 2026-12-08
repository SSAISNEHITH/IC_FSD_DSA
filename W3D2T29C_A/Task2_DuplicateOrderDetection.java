import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Task2_DuplicateOrderDetection {
    public static void findDuplicates(int[] orderIds) {
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>();

        for (int id : orderIds) {
            if (!seen.add(id)) {
                duplicates.add(id);
            }
        }

        if (duplicates.isEmpty()) {
            System.out.println("No duplicate order IDs found.");
        } else {
            System.out.println("Duplicate Order IDs: " + duplicates);
        }
    }

    public static void main(String[] args) {
        int[] orders = {501, 502, 503, 501, 504, 502, 505, 501};
        findDuplicates(orders);
    }
}
