import java.util.Scanner;
class QP1Q6{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Your total working hours=");
        int hours=sc.nextInt();
        int rsph=200;
        int osph=300;
        int rh=40;
        int fp;
        if(hours>rh){
            int ewh=hours-rh;
            fp=(rh*rsph)+(ewh*osph);
        }else{
            fp=hours*200;
        }System.out.println(fp);
    }
}