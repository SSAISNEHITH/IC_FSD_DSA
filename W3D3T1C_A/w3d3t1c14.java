import java.util.Scanner;

public class w3d3t1c14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<arr.length;i++) {
            arr[i] = scanner.nextInt();
        }
        for(int i=0;i<arr.length;i++) {
            for(int j=i+1;j<arr.length;j++) {
                if(arr[i]==arr[j]) {
                    System.out.println(arr[i]+" ");
                }
            }
        }
        //Time Complexity: O(n^2)
        //Space Complexity: O(1)
    }
}
