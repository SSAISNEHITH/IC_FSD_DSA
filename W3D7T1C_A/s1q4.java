import java.util.Scanner;

public class s1q4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number=");
        int n=sc.nextInt();
        int o=n;
        int s=0;
        while(n!=0){
            int d=n%10;
            s+=(d*d*d);
            n/=10;
        }
        if(s==o){
            System.out.println("ArmaStrong");
        }else{
            System.out.println("Not ArmaStrong");
        }
    }
}
