import java.util.Scanner;
public class QP1Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number=");
        int n = sc.nextInt();
        int ld=n%10;
        int fd;
        while(n>0){
            int d=n%10;
            n/=10;
            fd=n;
        }
        System.out.println(ld);
        System.out.println(fd);
    }
}
