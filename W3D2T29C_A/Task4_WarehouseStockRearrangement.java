import java.util.Arrays;

public class Task4_WarehouseStockRearrangement {
    public static void moveZeroStockToEnd(int[] stock) {
        int insertPos = 0;

        // Shift non-zero elements forward while maintaining relative order
        for (int i = 0; i < stock.length; i++) {
            if (stock[i] != 0) {
                stock[insertPos++] = stock[i];
            }
        }

        // Fill remaining positions with zero
        while (insertPos < stock.length) {
            stock[insertPos++] = 0;
        }
    }

    public static void main(String[] args) {
        int[] stock = {0, 25, 0, 40, 15, 0, 30};
        moveZeroStockToEnd(stock);
        System.out.println("Rearranged Stock: " + Arrays.toString(stock));
    }
}
