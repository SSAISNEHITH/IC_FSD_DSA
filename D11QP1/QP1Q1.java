import java.util.Scanner;

public class QP1Q1 {
    public static void main(String[] args) {
      
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter Cost Price=");
     int cp=sc.nextInt();
     System.out.println("Enter profit percentage=");
     int pp=sc.nextInt();
     int sp=cp+(cp*pp/100);
     System.out.println(sp);
    }
}
