
import java.util.Scanner;

public class Con5 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter first side=");
    int s1=sc.nextInt();
    System.out.println("Enter Second side of the triangle=");
    int s2=sc.nextInt();
    System.out.println("Enter third side=");
    int s3=sc.nextInt();
    if(s1==s2 && s2==s3 ){
      System.out.println("Given sides forms a Equalteral triangle..");
    }else if (s1==s2|s2==s3 && s1!=s2|s2!=s3) {
        System.out.println("Given triangle is a isosceles Triangle...");
    }else{
      System.out.println("Given triangle is a scalene triangle");
    }

  }
}
