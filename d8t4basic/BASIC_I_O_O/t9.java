
import java.util.Scanner;

public class t9 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter Principal Amount=");
    int p=sc.nextInt();
    System.out.println("Enter Rate of Intrest=");
    int r=sc.nextInt();
    System.out.println("Enter Time period=");
    int t=sc.nextInt();
    double intrest=(p*r*t)/100;
    System.out.println("Simple Intrest="+intrest);

  }
}
