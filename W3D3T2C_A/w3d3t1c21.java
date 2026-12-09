import java.util.Scanner;

public class w3d3t1c21 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of the array=");
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            System.out.println("Enter element=");
            arr[i]=sc.nextInt();
        }int tmp=arr[0];
        for(int i=0;i<size-1;i++){
            arr[i]=arr[i+1];
        }
        arr[size-1]=tmp;
        System.out.println("Array");
        for(int i=0;i<size;i++){
            System.out.println(arr[i]+" ");
        }
    }
    //time complexity=O(n)
    //Space Complexity=O(1)

}
