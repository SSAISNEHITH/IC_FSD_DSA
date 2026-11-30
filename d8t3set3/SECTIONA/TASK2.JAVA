import java.util.Scanner;
public class task2{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter N:");
        int n=sc.nextInt();
        int i=1;
        do{
            System.out.println(i);
            i++;
        }while(i<=n);
    }
}