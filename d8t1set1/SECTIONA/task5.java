
import java.util.Scanner;

public class task5{
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a number=");
    int num=sc.nextInt();
    String s1=String.valueOf(num);
    StringBuffer s2 =new StringBuffer(s1);
    s2.reverse();
    if(s1.equals(s2.toString())){
      System.out.println("Given Number is Palindrom");
    }else{
      System.out.println("Not a Palindrome");
    }
  }
}