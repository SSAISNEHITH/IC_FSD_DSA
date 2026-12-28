import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Q19_AverageOfSubarraysK {
    public static List<Double> findAverages(int[] arr, int k) {
        List<Double> averages = new ArrayList<>();
        if (arr.length < k || k <= 0) return averages;
        double windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }
        averages.add(windowSum / k);
        for (int i = k; i < arr.length; i++) {
            windowSum += arr[i] - arr[i - k];
            averages.add(windowSum / k);
        }
        return averages;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        int k = sc.nextInt();
        System.out.println(findAverages(arr, k));
        sc.close();
    }
}
