import java.util.Scanner;

public class s7q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long binary = sc.nextLong();
        int decimal = 0, base = 1;
        
        while (binary > 0) {
            long lastDigit = binary % 10;
            decimal += lastDigit * base;
            base *= 2;
            binary /= 10;
        }
        
        System.out.println(decimal);
        sc.close();
    }
}
