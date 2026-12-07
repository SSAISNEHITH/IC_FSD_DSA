import java.util.Scanner;

public class s3q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a three-digit number (100 - 999): ");
        int num = sc.nextInt();

        if (num < 100 || num > 999) {
            System.out.println("Please enter a valid three-digit number.");
            sc.close();
            return;
        }

        String[] ones = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
                         "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen",
                         "Seventeen", "Eighteen", "Nineteen"};
        String[] tens = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};

        int h = num / 100;
        int rem = num % 100;
        StringBuilder words = new StringBuilder();

        words.append(ones[h]).append(" Hundred");
        if (rem > 0) {
            words.append(" ");
            if (rem < 20) {
                words.append(ones[rem]);
            } else {
                words.append(tens[rem / 10]);
                if (rem % 10 > 0) {
                    words.append(" ").append(ones[rem % 10]);
                }
            }
        }

        System.out.println("In Words: " + words.toString());
        sc.close();
    }
}
