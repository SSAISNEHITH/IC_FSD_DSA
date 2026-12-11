public class W3D5T1c6 {
    public static int maxCircularSum(int[] arr) {
        int totalSum = 0;
        int maxSum = arr[0], curMax = 0;
        int minSum = arr[0], curMin = 0;

        for (int num : arr) {
            curMax = Math.max(curMax + num, num);
            maxSum = Math.max(maxSum, curMax);

            curMin = Math.min(curMin + num, num);
            minSum = Math.min(minSum, curMin);

            totalSum += num;
        }
        return (maxSum > 0) ? Math.max(maxSum, totalSum - minSum) : maxSum;
    }

    public static void main(String[] args) {
        int[] arr = {5, -3, 5};
        System.out.println(maxCircularSum(arr));
    }
}
