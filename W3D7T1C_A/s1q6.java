import java.util.Scanner;
import java.util.TreeSet;

public class s1q6 {
    public static void main(String[] args) {
        Scanner scc=new Scanner(System.in);
        System.out.println("Enter size=");
        int size=scc.nextInt();
        int[] a=new int[size];
        TreeSet<Integer> ts=new TreeSet<>();
        for(int i=0;i<size;i++){
            System.out.println("Enter element=");
            a[i]=scc.nextInt();
            ts.add(a[i]);
        }
        System.out.println(ts);
    }
}
