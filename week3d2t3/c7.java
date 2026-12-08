import java.util.Scanner;

public class c7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number=");
        long N=sc.nextInt();
        int c=0;
        while(N!=0){
            N/=10;
            c++;
        }
        System.out.println("Count of digits="+c);
    }
}
