import java.util.Scanner;

public class w3d3t1c13 {
   public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter the size of the array: ");
    int n = scanner.nextInt();
    int[] arr = new int[n];
    for(int i=0;i<arr.length;i++) {
        arr[i] = scanner.nextInt();
    }
    System.out.print("Enter the element to be checked: ");
    int element = scanner.nextInt();
    int count = 0;
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] == element) {
            count++;
        }
    }
    System.out.println("The element " + element + " occurs " + count + " times in the array.");
   } 
   //Time Complexity: O(n)
   //Space Complexity: O(1)
}
