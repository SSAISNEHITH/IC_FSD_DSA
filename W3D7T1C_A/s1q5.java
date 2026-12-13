import java.util.Scanner;
public class s1q5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size=");
        int size=sc.nextInt();
        int[] array1=new int[size];
        int largestelement=Integer.MIN_VALUE;
        int secondLargestelement=0;
        for(int i=0;i<size;i++){
            System.out.println("Ennter a element=");
            array1[i]=sc.nextInt();
            if(array1[i]>largestelement){
                secondLargestelement=largestelement;
                largestelement=array1[i];
            }
        }System.out.println(secondLargestelement);
    }
}
