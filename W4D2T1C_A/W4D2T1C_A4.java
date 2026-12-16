import java.util.Scanner;

public class W4D2T1C_A4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of the array=");
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            System.out.println("Enter Element=");
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<size;i++){
            for(int j=i;j<size;j++){
                int sum=0;
                for(int k=i;k<=j;k++){
                    System.out.print(arr[k]+" ");   
                    sum+=arr[k];
                                     
                }
                System.out.print("\tSum="+sum);
                System.out.println();
            }
        }

    }
}
