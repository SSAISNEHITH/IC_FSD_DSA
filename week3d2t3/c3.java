import java.util.Scanner;

public class c3 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a Number=");
    int s=sc.nextInt();
    if(s>=0){
        System.out.println("Positive");
    }else{
        System.out.println("Negative");
    }
  }  
}
