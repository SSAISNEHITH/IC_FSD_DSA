package ConditionalSt;

import java.util.Scanner;

public class t1 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a Whole Number=");
    long n=sc.nextLong();
    if(n>0){
      System.out.println(n+" is Positive Number");
    }else if(n<0){
            System.out.println(n+" is Negative Number");
    }else{
      System.out.println("zeor....");
    }
  }
}
