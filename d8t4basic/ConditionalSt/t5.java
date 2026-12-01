package ConditionalSt;
import java.util.Scanner;
public class t5 {
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);
    System.out.println("Enter your Age=");
    int age=s.nextInt();
    if(age>=18){
      System.out.println("You are Eligible for Voting");
    }else{
      System.out.println("You are Not Eligible for Voting"); 

    }
  }
}
