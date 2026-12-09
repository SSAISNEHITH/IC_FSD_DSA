import java.util.Scanner;

public class w3d3t1c3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n= sc.nextInt();
        int[] arr =new int[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter the element at index "+i);
            arr[i]=sc.nextInt();
        }
        int avg= 0;
        int sum = 0;
        for(int i=0;i<n;i++){
            sum += arr[i];
        }
        avg = sum / n;
        System.out.println("The average of elements of the array is: " + avg);
        //Time Complexity: O(n)
        //Space Complexity: O(1) 
        }
}
