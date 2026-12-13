import java.util.Scanner;

public class s7q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        
        if (str.isEmpty()) {
            System.out.println("");
            sc.close();
            return;
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append(str.charAt(0));
        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) != str.charAt(i - 1)) {
                sb.append(str.charAt(i));
            }
        }
        
        System.out.println(sb.toString());
        sc.close();
    }
}
