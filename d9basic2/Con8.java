
import java.util.Scanner;

public class Con8 {
  public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.println("ENter A Number=");
      long n=sc.nextLong();
      if(n>=10 && n<=99){
        System.out.println("Entered Numbeer is Two digit");
      }else if(n>=100 && n<=999){
        System.out.println("Given Number is a Three Digit Number");
      }else if(n>999){
        System.out.println("Given Number is more-than-three-digit ");
      }
  }
}
