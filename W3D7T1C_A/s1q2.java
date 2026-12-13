import java.util.Scanner;

public class s1q2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number=");
        int n=sc.nextInt();
        int nr=n;
        int rn=0;
        while(nr!=0){
            int d=nr%10;
            rn=rn*10+d;
            nr/=10;
        }
        String res= n==rn?"Palindrome":"Not Palindrome";
        System.out.println(res);
    }
}
