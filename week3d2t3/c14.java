import java.util.Scanner;

public class c14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of the array=");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int s=arr[0];
        for(int i=0;i<arr.length;i++){
            if(s>arr[i]){
                s=arr[i];
            }
        }
        System.out.println("Smallest Number="+s);
    }
}
