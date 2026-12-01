import java.util.Scanner;

public class t3 {
  public static void main(String [] args){

  
  Scanner s=new Scanner(System.in);
    System.out.println("Enter two numbers=");
    int a=s.nextInt();
    int b=s.nextInt();
    System.out.println("Sum="+(a+b));
    System.out.println("Sub="+(a-b));
    System.out.println("Mul="+(a*b));
    System.out.println("Div="+(a/b));
}
}