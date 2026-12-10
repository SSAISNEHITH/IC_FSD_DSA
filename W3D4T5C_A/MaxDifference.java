public class MaxDifference {
    public static int maxDiff(int[] arr) {
        int minElement = arr[0];
        int maxDiff = arr[1] - arr[0];

        for (int j = 1; j < arr.length; j++) {
            if (arr[j] - minElement > maxDiff) {
                maxDiff = arr[j] - minElement;
            }
            if (arr[j] < minElement) {
                minElement = arr[j];
            }
        }
        return maxDiff;
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 10, 6, 4, 8, 1};
        System.out.println(maxDiff(arr));
    }
}
