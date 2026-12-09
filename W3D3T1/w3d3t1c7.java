import java.util.Scanner;

public class w3d3t1c7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of the array=");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            System.out.println("Enter element=");
            int el=sc.nextInt();
            arr[i]=el;
        }
        System.out.println("Enter Key=");
        int k=sc.nextInt();
        boolean found=false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==k){
System.out.println("Found");
found=true;
break;
            }
        }
        if(!found){
            System.out.println("Not Found");
        }
        //time complexity=O(n)
        //space Complexity=O(n)
    }
}
