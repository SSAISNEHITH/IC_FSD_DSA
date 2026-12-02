
import java.util.Scanner;

public class Basic9 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter number to divided=");
    int n1=sc.nextInt();
    System.out.println("Enter Number to divisor= ");
    int n2=sc.nextInt();
    int rem=n1%n2;
    System.out.println("Reminder="+rem);
  }
}
