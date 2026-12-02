
import java.util.Scanner;

public class Con9 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter your Experience in years");
    int e=sc.nextInt();
    int s=15000;
    int b=e*(s*20/100);
    System.out.println("Your Bonus="+b);
  }
}
