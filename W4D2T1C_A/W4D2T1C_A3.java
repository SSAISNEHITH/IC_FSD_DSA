import java.util.Scanner;
public class W4D2T1C_A3 {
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
                System.out.println("Starting Index="+i+"\tEnding Index="+j);
                for(int k=i;k<=j;k++){
                    System.out.print(arr[k]+" ");                    
                }
                System.out.println("\n");
            }
        }
    }
}
