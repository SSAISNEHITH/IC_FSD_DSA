import java.util.*;

public class s4q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String s = sc.next();

        System.out.print("Enter number of dictionary words: ");
        int dictSize = sc.nextInt();
        Set<String> dict = new HashSet<>();
        System.out.println("Enter dictionary words:");
        for (int i = 0; i < dictSize; i++) {
            dict.add(sc.next());
        }

        int n = s.length();
        boolean[] dp = new boolean[n + 1];
        dp[0] = true;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && dict.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }

        System.out.println("Can be segmented: " + dp[n]);
    }
}
