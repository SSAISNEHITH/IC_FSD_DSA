import java.util.Scanner;
public class task1{
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number:");
    int num=sc.nextInt();
    sc.close();
    String type = (num % 2 == 0) ? "Even" : "Odd";
    System.out.println("Given Number is "+type);
  }
}