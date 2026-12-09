import java.util.Scanner;

public class w3d3t1c1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n= sc.nextInt();
        int[] arr =new int[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter the element at index "+i);
            arr[i]=sc.nextInt();
        }
        System.out.println("The elements of the array are:");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println(); //Time Complexity: O(n)
        //Space Complexity: O(1) 
        }
}