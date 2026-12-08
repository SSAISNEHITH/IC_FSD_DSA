import java.util.Scanner;
public class c13 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of the array");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=1;i<=n;i++){
            System.out.println("Enter "+i+" Array element=");
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter A Number=");
        int c=sc.nextInt();
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>c){
                count++;
            }
        }System.out.println("total ="+count);
    }
}
