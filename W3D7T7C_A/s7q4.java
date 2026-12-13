import java.util.*;

public class s7q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        List<Integer> pos = new ArrayList<>();
        List<Integer> neg = new ArrayList<>();
        
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            if (arr[i] >= 0) {
                pos.add(arr[i]);
            } else {
                neg.add(arr[i]);
            }
        }
        
        int[] res = new int[n];
        int i = 0, p = 0, ng = 0;
        while (p < pos.size() && ng < neg.size()) {
            res[i++] = pos.get(p++);
            res[i++] = neg.get(ng++);
        }
        while (p < pos.size()) {
            res[i++] = pos.get(p++);
        }
        while (ng < neg.size()) {
            res[i++] = neg.get(ng++);
        }
        
        System.out.println(Arrays.toString(res));
        sc.close();
    }
}
