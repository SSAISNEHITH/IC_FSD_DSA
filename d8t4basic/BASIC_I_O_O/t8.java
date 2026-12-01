import java.util.Scanner;

public class t8 {
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);
    System.out.println("Enter two numbers=");
    int a=s.nextInt();
    int b=s.nextInt();
    System.out.println("a="+a+" b="+b);
    a=a+b;
    b=a-b;
    a=a-b;
    System.out.println("after swaping---\na="+a+"\tb="+b);

  }
}
