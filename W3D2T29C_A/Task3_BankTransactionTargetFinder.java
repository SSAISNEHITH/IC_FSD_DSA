import java.util.HashMap;
import java.util.Map;

public class Task3_BankTransactionTargetFinder {
    public static void findTransactionPair(int[] transactions, int target) {
        Map<Integer, Integer> visited = new HashMap<>();

        for (int i = 0; i < transactions.length; i++) {
            int complement = target - transactions[i];
            if (visited.containsKey(complement)) {
                int prevIndex = visited.get(complement);
                System.out.println("Matching transactions found: " + complement + " (index " + prevIndex + ") and "
                        + transactions[i] + " (index " + i + ")");
                return;
            }
            // Store first occurrence to ensure earliest indices
            visited.putIfAbsent(transactions[i], i);
        }

        System.out.println("No matching transactions");
    }

    public static void main(String[] args) {
        int[] transactions = {1200, 450, 800, 350, 1500};
        int target = 1150;
        findTransactionPair(transactions, target);
    }
}
