import java.util.Scanner;

public class w3d3t1c4 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the size of the array");
    int n= sc.nextInt();  
    int e=0,o=0;  
    int[] arr=new int[n];
    for(int i=0;i<arr.length;i++){
        System.out.println("Enter Element of array");
        int el=sc.nextInt();
        if(el%2==0){
            e++;   
        }else{
            o++;
        }
    }System.out.println("No of Even="+e+"No of Odd="+o);
    }
//Time Complexity=O(n)
//Space Complexity=O(1)
}
