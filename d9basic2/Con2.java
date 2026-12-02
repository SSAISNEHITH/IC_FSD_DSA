import java.util.Scanner;
public class Con2 {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a character=");
    char c=sc.next().charAt(0);
    if(c>='A' && c<='Z'){
        System.out.println("You have entered a capital letter");
    }else if(c>='a' && c<='z'){
        System.out.println("You have entered a small letter");
    }else if(c>='0' && c<='9'){
        System.out.println("You have entered a digit");
    }else{
        System.out.println("You have entered a special character");  
}
}
}