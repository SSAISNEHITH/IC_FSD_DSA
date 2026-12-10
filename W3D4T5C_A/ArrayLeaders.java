import java.util.ArrayList;
import java.util.Collections;

public class ArrayLeaders {
    public static void findLeaders(int[] arr) {
        ArrayList<Integer> leaders = new ArrayList<>();
        int maxRight = arr[arr.length - 1];
        leaders.add(maxRight);

        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] > maxRight) {
                maxRight = arr[i];
                leaders.add(maxRight);
            }
        }

        Collections.reverse(leaders);
        for (int leader : leaders) {
            System.out.print(leader + " ");
        }
    }

    public static void main(String[] args) {
        int[] arr = {16, 17, 4, 3, 5, 2};
        findLeaders(arr);
    }
}
