import java.util.Scanner;

public class ReverseNumberStringBuffer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();

        StringBuffer sb = new StringBuffer(String.valueOf(num));
        sb.reverse();

        int reversed = Integer.parseInt(sb.toString());

        System.out.println("Reversed number: " + reversed);
        scanner.close();
    }
}
