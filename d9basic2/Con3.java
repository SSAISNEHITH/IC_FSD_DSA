import java.util.Scanner;

public class Con3 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter Three diff Numbers=");
    int n1=sc.nextInt();
    int n2=sc.nextInt();
    int n3=sc.nextInt();
    if(n1>n2|n1>n2 && n1<n3|n1<n2){
      System.out.println(n1+" is middle value");
    }else if(n2>n1|n2>n3 && n2<n3|n2<n1){
      System.out.println(n2 +" is middle value");
    }else if(n3>n1|n3>n2 && n3<n2|n3<n1){
      System.out.println(n3 +" is mid value");
    }else{
      System.out.println("Can't Determine...");
    }
  }
}
