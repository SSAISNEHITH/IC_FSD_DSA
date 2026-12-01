package ConditionalSt;

import java.util.Scanner;

public class t10 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a number=");
    int n=sc.nextInt();
    if(n%5==0 && n%11==0){
      System.out.println("Given Number is divisible by both 5 and 11");
    }else{
      System.out.println("Given Number can,t be divisible by both 5 and 11");
    }
  }
}
