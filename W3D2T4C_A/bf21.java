import java.util.Scanner;

public class bf21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.next();
        String s2 = sc.next();
        if (s1.length() != s2.length()) {
            System.out.println("Not Anagram");
            return;
        }
        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            int c1 = 0;
            int c2 = 0;
            for (int j = 0; j < s1.length(); j++) {
                if (s1.charAt(j) == c) {
                    c1++;
                }
                if (s2.charAt(j) == c) {
                    c2++;
                }
            }
            if (c1 != c2) {
                System.out.println("Not Anagram");
                return;
            }
        }
        System.out.println("Anagram");
    }
}
