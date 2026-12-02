import java.util.Scanner;

public class Con6 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("ENter Your UNITs Consumed=");
    int uu=sc.nextInt();
    int charge=0;
    if(uu<=100){
      charge+=uu*2;
    }
    else if(uu>100&&uu<=200){
      charge+=uu*3;
    }else if(uu>200){
      charge+=uu*5;
    }
    System.out.println(charge);
  }
  
}
