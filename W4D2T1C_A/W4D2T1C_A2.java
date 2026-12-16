import java.util.Scanner;

public class W4D2T1C_A2{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of the array=");
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            System.out.println("Enter Element=");
            arr[i]=sc.nextInt();
        }
        int count=0;
        for(int i=0;i<size;i++){
            for(int j=i;j<size;j++){
                 count++;
            }
        }
        System.out.println(count);
    }
}