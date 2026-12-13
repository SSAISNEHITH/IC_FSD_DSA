import java.util.Scanner;

public class s7q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        int target = sc.nextInt();
        
        int minLen = Integer.MAX_VALUE;
        int left = 0, sum = 0;
        
        for (int right = 0; right < n; right++) {
            sum += nums[right];
            while (sum >= target) {
                minLen = Math.min(minLen, right - left + 1);
                sum -= nums[left++];
            }
        }
        
        System.out.println(minLen == Integer.MAX_VALUE ? 0 : minLen);
        sc.close();
    }
}
