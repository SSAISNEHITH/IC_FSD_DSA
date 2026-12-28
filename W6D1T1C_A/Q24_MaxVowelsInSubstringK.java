import java.util.Scanner;

public class Q24_MaxVowelsInSubstringK {
    private static boolean isVowel(char c) {
        c = Character.toLowerCase(c);
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }

    public static int maxVowels(String s, int k) {
        if (s.length() < k || k <= 0) return 0;
        int vowels = 0;
        for (int i = 0; i < k; i++) {
            if (isVowel(s.charAt(i))) vowels++;
        }
        int maxVowels = vowels;
        for (int i = k; i < s.length(); i++) {
            if (isVowel(s.charAt(i))) vowels++;
            if (isVowel(s.charAt(i - k))) vowels--;
            maxVowels = Math.max(maxVowels, vowels);
        }
        return maxVowels;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int k = sc.nextInt();
        System.out.println(maxVowels(s, k));
        sc.close();
    }
}
