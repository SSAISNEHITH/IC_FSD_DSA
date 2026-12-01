package ConditionalSt;

import java.util.Scanner;

public class t2 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a  Number=");
    long n=sc.nextLong();
    if(n%2==0){
      System.out.println(n+" is Even Number");
    }else{
            System.out.println(n+" is Odd Number");
    }
  }
}
