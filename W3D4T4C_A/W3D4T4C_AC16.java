import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class W3D4T4C_AC16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Map<Integer, Integer> freq = new LinkedHashMap<>();

        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            freq.put(val, freq.getOrDefault(val, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
