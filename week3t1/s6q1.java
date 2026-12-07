import java.util.Scanner;

public class s6q1 {
    public static boolean isValidEmail(String email) {
        if (email == null || email.isEmpty() || email.contains(" ")) {
            return false;
        }

        int atIndex = email.indexOf('@');
        int lastAtIndex = email.lastIndexOf('@');

        // Must contain exactly one '@' and it cannot be the first character
        if (atIndex <= 0 || atIndex != lastAtIndex) {
            return false;
        }

        String domainPart = email.substring(atIndex + 1);
        int dotIndex = domainPart.indexOf('.');

        // Domain must have characters before and after '.', and cannot end with '.'
        if (dotIndex <= 0 || dotIndex == domainPart.length() - 1) {
            return false;
        }

        String extension = domainPart.substring(domainPart.lastIndexOf('.') + 1);
        return extension.length() >= 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter email address: ");
        String email = sc.nextLine();

        if (isValidEmail(email)) {
            System.out.println("Valid Email Address.");
        } else {
            System.out.println("Invalid Email Address.");
        }
        sc.close();
    }
}
