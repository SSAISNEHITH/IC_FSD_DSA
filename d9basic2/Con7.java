import java.util.Scanner;

public class Con7 {
  public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Your Attendence Percentage");
    int ap=sc.nextInt();
    if(ap>=75){
      System.out.println("Eligible for examination..");
    }else{
      System.out.println("Not Elligible for Examinaton");
    }
  }
}
