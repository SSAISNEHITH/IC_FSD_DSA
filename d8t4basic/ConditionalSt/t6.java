package ConditionalSt;

import java.util.Scanner;

public class t6 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a Year=");
    int n=sc.nextInt();
    if(n%4==0 && n%100!=0 || n%400==0){
      System.out.println(n+" is Leap Year");
    }else{
            System.out.println(n+" is Not Leap Year");
  }
}
}