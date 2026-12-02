
import java.util.Scanner;

public class Basic7 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter total number of minutes=");
    long tm=sc.nextLong();
    long h=tm/60;
    tm=tm%60;
    long m=h/1;
    System.out.println("Total hours="+h+"\tMinutes="+m);
  }
}
