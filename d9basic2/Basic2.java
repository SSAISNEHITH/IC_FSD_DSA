
import java.util.Scanner;

public class Basic2 {
  public static void main(String[] args) {
    Scanner s = new Scanner(System.in);
    System.out.println("Enter No of days=");
    int d=s.nextInt();
    int year=d/365;
    d=d%365;
    int week=d/7;
    d=d%7;
    int day=d/1;
    System.out.println("YEar="+year+"\tWeek="+week+"\tDays="+day);
  }
}
