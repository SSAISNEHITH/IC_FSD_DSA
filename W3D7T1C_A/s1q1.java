import java.util.Scanner;

public class s1q1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number=");
        int n=sc.nextInt();
        int rn=0;
        while(n!=0){
            int d=n%10;
            rn=rn*10+d*1;
            n/=10;
        }
        System.out.println(rn);
    }
}