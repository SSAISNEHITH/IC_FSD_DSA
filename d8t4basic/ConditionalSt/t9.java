package ConditionalSt;

import java.util.Scanner;

public class t9 {
  /*Write a Java program to calculate grades based on marks:
90–100: A
75–89: B
60–74: C
35–59: D
Below 35: Fail*/
public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter your Marks=");
  int m=sc.nextInt();
  if(m>=90){
    System.out.println("A Grade...");
  }else if(m>=75 && m<=89){
    System.out.println("B Grade..");
  }else if(m>=60 && m<=74){
    System.out.println("C Grade..");
  }else if(m>=35 && m<=59){
    System.out.println("D Grade...");
  }else{
    System.out.println("Fail.!..");
  }
}
}
