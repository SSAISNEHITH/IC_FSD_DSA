package ConditionalSt;

import java.util.Scanner;

public class t3 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a Two Number=");
    int n=sc.nextInt();
    int n2=sc.nextInt();
    if(n>n2){
      System.out.println(n+" is Bigger Number");
    }else if(n2>n){
            System.out.println(n2+" is Bigger Number");
    }else{
      System.out.println("Equal....");
    }
  }
}
