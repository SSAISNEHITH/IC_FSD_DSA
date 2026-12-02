import java.util.Scanner;
public class Basic10 {
  public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    System.out.println("Enter original price and gst perceentage=");
    int i=sc.nextInt();
    int p=sc.nextInt();
    int gst=i+(p*i/100);
    System.out.println("Final price after gst="+gst);
  }
}
