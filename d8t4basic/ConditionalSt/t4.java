package ConditionalSt;

import java.util.Scanner;

public class t4 {
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a Three Number=");
    int n1=sc.nextInt();
    int n2=sc.nextInt();
    int n3=sc.nextInt();
    if(n1>n2 && n1>n3){
      System.out.println(n1+" is Bigger Number");
    }else if(n2>n1 && n2>n3){
            System.out.println(n2+" is Bigger Number");
    }else if(n3>n1 && n3>n2){
      System.out.println(n3+" is Bigger Number");
    }
    else{
      System.out.println("Cant determine or Equal....");
    }
  }
}
