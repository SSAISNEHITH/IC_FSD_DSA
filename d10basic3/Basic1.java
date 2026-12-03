import java.util.Scanner;
public class basicsb1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter login time: ");
        int login = sc.nextInt();
        System.out.print("Enter logout time: ");
        int logout = sc.nextInt();
        int start = login / 100 * 60 + login % 100;
        int end = logout / 100 * 60 + logout % 100;
        int total = end - start;
        System.out.println("Hours: " + total / 60);
        System.out.println("Minutes: " + total % 60);
    }
}
