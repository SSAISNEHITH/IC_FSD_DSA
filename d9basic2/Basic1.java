import java.util.Scanner;

public class Basic1{
  public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter total Amount=");
  double amount=sc.nextDouble();
  System.out.println("Enter Discount Percentage=");
  double percentage=sc.nextDouble();
  System.out.println("Final Bill="+(amount-(amount*percentage/100)));

  //2
  }
}