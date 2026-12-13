import java.util.Scanner;

public class s7q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        long square = (long) num * num;
        
        int temp = num;
        long mod = 1;
        while (temp > 0) {
            mod *= 10;
            temp /= 10;
        }
        
        if (num >= 0 && square % mod == num) {
            System.out.println("Automorphic");
        } else {
            System.out.println("Not Automorphic");
        }
        sc.close();
    }
}
