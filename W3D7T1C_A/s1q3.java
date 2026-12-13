import java.util.Scanner;

public class s1q3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number=");
        int  n =sc.nextInt();
        int  l=(int)Math.sqrt(n);
        boolean f=false;
        for(int i=2;i<=l;i++){
            if(n%i==0){
                System.out.println("Not Prime!");
                f=true;
                break;
            }
        }
        if(!f){
            System.out.println("Prime");
        }
    }
}
