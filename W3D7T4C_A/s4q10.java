import java.util.Arrays;
import java.util.Scanner;

public class s4q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of coin denominations: ");
        int m = sc.nextInt();
        int[] coins = new int[m];

        System.out.println("Enter coin denominations:");
        for (int i = 0; i < m; i++) {
            coins[i] = sc.nextInt();
        }

        System.out.print("Enter target amount: ");
        int amount = sc.nextInt();

        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }

        int ans = dp[amount] > amount ? -1 : dp[amount];
        System.out.println("Minimum Coins Required: " + ans);
    }
}
