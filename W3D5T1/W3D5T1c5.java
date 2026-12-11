import java.util.*;

public class W3D5T1c5 {
    public static int minDist(int[] arr, int x, int y) {
        int lastX = -1, lastY = -1;
        int minDistance = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                lastX = i;
                if (lastY != -1) {
                    minDistance = Math.min(minDistance, Math.abs(lastX - lastY));
                }
            } else if (arr[i] == y) {
                lastY = i;
                if (lastX != -1) {
                    minDistance = Math.min(minDistance, Math.abs(lastX - lastY));
                }
            }
        }
        return (minDistance == Integer.MAX_VALUE) ? -1 : minDistance;
    }

    public static void main(String[] args) {
        int[] arr = {3, 5, 4, 2, 6, 5, 6, 6, 5, 4, 8};
        System.out.println(minDist(arr, 5, 6));
    }
}
