import java.util.Scanner;

public class c10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number=");
        int N=sc.nextInt();
        int p=0;
        while(N!=0){
            int d=N%10;
            p=p*10+d;
            N/=10;
        }
        System.out.println("Reversed Number="+p);
    }
}
