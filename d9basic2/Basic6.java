import java.util.Scanner;

public class Basic6 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter Five Subjecct marks one by one out of 100=");
    double m1=sc.nextDouble();
    double m2=sc.nextDouble();
    double m3=sc.nextDouble();
    double m4=sc.nextDouble();
    double m5=sc.nextDouble();
    double gm=m1+m2+m3+m4+m5;
    System.out.println("Percentage="+(gm/500*100));
    
  }
}
