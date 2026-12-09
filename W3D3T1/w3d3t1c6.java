import java.util.Scanner;

public class w3d3t1c6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("ENter Size of the array=");
        int n = sc.nextInt();
        int[] arr=new int[n];
        int large=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            System.out.println("Enter Ellement=");
            int el=sc.nextInt();
            if(el<large){
                large=el;
            }
            arr[i]=el;
        }
        System.out.println(large);
        //time complexity=O(n)
        //space Complexity=O(n)
    }
}
