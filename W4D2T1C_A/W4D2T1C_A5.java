import java.util.Scanner;

public class W4D2T1C_A5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of the array=");
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            System.out.println("Enter Element=");
            arr[i]=sc.nextInt();
        }
        
                int msum=Integer.MIN_VALUE;
        for(int i=0;i<size;i++){
            for(int j=i;j<size;j++){
                int sum=0;
                for(int k=i;k<=j;k++){
                    sum+=arr[k];
                                     
                }if(msum<sum)   msum=sum;
            }
        }
        System.out.println(msum);

    }
}
