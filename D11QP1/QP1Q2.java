import java.util.Scanner;

public class QP1Q2 {
    public static void main(String[] args) {
        //Write a program to calculate the total 
        // selling price after adding a given profit
        //  percentage to the cost price   
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter character=");
        char c = sc.next().charAt(0);
        String s = "aeiouAEIOU";
        if (s.indexOf(c) >= 0) {
            System.out.println("Vowel");
        } else {
            System.out.println("Consonant");
        }
        sc.close();
    }
}
