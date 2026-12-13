import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class s1q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a word=");
        String w = sc.next();

        Map<Character, Integer> freq = new LinkedHashMap<>();
        for (int i = 0; i < w.length(); i++) {
            char c = w.charAt(i);
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(entry.getKey()).append("=").append(entry.getValue());
        }
        System.out.println(sb.toString());
    }
}
