import java.util.Scanner;

public class s6q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter String 1: ");
        String s1 = sc.next();
        System.out.print("Enter String 2: ");
        String s2 = sc.next();
        
        if (s1.length() == s2.length() && (s1 + s1).contains(s2)) {
            System.out.println("Rotation");
        } else {
            System.out.println("Not Rotation");
        }
        sc.close();
    }
}
