import java.util.Scanner;
public  class task2{
  public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    System.out.println("Enter three different numbers=");
    int a=sc.nextInt();
    int b=sc.nextInt();
    int c=sc.nextInt();
    if((a>b) && (a>c)){
      System.out.println("Among the THree"+a+"is Bigger Number");

    }else if((b>a)&&(b>c)){
      System.out.println("Among the THree"+b+"is Bigger Number");
    }else{
            System.out.println("Among the THree"+c+"is Bigger Number");
    }
  }
}