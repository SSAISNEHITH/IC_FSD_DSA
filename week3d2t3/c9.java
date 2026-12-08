import java.util.Scanner;

public class c9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number=");
        int N=sc.nextInt();
        int p=0;
        while(N!=0){
            int d=N%10;
           if(p<d){
            p=d;
           }
            N/=10;
        }
        System.out.println("Largest of digits="+p);
    }
}
