import java.util.Scanner;
class QP1Q4{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n_th number=");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            if(i%2==0 && i%5==0){
                System.out.println("\s"+i);
            }
        }

    }
}