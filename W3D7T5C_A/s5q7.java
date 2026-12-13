import java.util.Scanner;

public class s5q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int[] freq = new int[256];
        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i)]++;
        }

        char[] chars = str.toCharArray();

        // Simple Bubble Sort based on frequency descending, then alphabetical ascending
        for (int i = 0; i < chars.length - 1; i++) {
            for (int j = 0; j < chars.length - i - 1; j++) {
                boolean swap = false;
                if (freq[chars[j]] < freq[chars[j + 1]]) {
                    swap = true;
                } else if (freq[chars[j]] == freq[chars[j + 1]] && chars[j] > chars[j + 1]) {
                    swap = true;
                }

                if (swap) {
                    char temp = chars[j];
                    chars[j] = chars[j + 1];
                    chars[j + 1] = temp;
                }
            }
        }

        System.out.println(new String(chars));
        sc.close();
    }
}
