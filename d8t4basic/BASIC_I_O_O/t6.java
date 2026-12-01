
import java.util.Scanner;

public class t6 {
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);
    System.out.println("Enter Temp in Celicus degree=");
    double cel=s.nextDouble();
    double far=(2*cel)+30;
    System.out.println("TEmp in Ferenhite="+far);
  }
}
