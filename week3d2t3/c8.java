import java.util.Scanner;

public class c8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number=");
        int N=sc.nextInt();
        int p=1;
        while(N!=0){
            int d=N%10;
            p=p*d;
            N/=10;
        }
        System.out.println("Product of digits="+p);
    }
}
