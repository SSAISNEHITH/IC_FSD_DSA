package ConditionalSt;

import java.util.Scanner;

public class t8 {
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);
    System.out.println("Enter Your Marks=");
    int marks=s.nextInt();
    if(marks>=35){
      System.out.println("Passs...");
    }else{
      System.out.println("Fail.!");
    }
    s.close();
  }
}
