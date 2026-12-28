import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Q29_LongestSubstringExactlyKDistinct {
    public static int longestSubstringExactlyK(String s, int k) {
        if (k <= 0 || s.isEmpty()) return -1;
        Map<Character, Integer> freq = new HashMap<>();
        int left = 0, maxLen = -1;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            freq.put(c, freq.getOrDefault(c, 0) + 1);
            while (freq.size() > k) {
                char leftChar = s.charAt(left);
                if (freq.get(leftChar) == 1) {
                    freq.remove(leftChar);
                } else {
                    freq.put(leftChar, freq.get(leftChar) - 1);
                }
                left++;
            }
            if (freq.size() == k) {
                maxLen = Math.max(maxLen, right - left + 1);
            }
        }
        return maxLen;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int k = sc.nextInt();
        System.out.println(longestSubstringExactlyK(s, k));
        sc.close();
    }
}
