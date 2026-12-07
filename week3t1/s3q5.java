import java.util.Scanner;

public class s3q5 {
    static String convertBase(int num, int base) {
        if (num == 0) return "0";
        char[] chars = "0123456789ABCDEF".toCharArray();
        StringBuilder res = new StringBuilder();
        int temp = num;
        while (temp > 0) {
            res.insert(0, chars[temp % base]);
            temp /= base;
        }
        return res.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative decimal integer: ");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Negative numbers not supported.");
        } else {
            System.out.println("Binary:      " + convertBase(num, 2));
            System.out.println("Octal:       " + convertBase(num, 8));
            System.out.println("Hexadecimal: " + convertBase(num, 16));
        }
        sc.close();
    }
}
