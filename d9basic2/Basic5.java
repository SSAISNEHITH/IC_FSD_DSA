import java.util.Scanner;

public class Basic5 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter your basic salary=");
    int bs=sc.nextInt();
    System.out.println("Enter your HRA amount=");
    int hra=sc.nextInt();
    System.out.println("Enter your DA=");
    int da=sc.nextInt();
    System.out.println("Gross salary="+(hra+bs+da));
  }
}
