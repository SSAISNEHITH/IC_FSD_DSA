package ConditionalSt;

import java.util.Scanner;

public class t7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);
        char lowerCh = Character.toLowerCase(ch);
        if (lowerCh == 'a' || lowerCh == 'e' || lowerCh == 'i' || lowerCh == 'o' || lowerCh == 'u') {
            System.out.println(ch + " is a Vowel.");
        } else if (lowerCh >= 'a' && lowerCh <= 'z') {
            System.out.println(ch + " is a Consonant.");
        } else {
            System.out.println(ch + " is not an alphabet.");
        }
    }
}