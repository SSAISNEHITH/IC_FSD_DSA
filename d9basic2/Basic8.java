
import java.util.Scanner;

public class Basic8 {

  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter total quantity=");
    int q=sc.nextInt();
    System.out.println("Enter Price per unit=");
    int p=sc.nextInt();
    int tb=q*p;
    System.out.println("Total Price="+tb);
   
  }

}
