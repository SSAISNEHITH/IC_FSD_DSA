import java.util.Scanner;

public class t7 {
  public static void main(String[] args) {
  Scanner s=new Scanner(System.in);
    System.out.println("Enter two numbers=");
    int a=s.nextInt();
    int b=s.nextInt();
    System.out.println("a="+a+" b="+b);
    int c=a;
    a=b;
    b=c;
    System.out.println("after swaping---\na="+a+"\tb="+b);
}
}