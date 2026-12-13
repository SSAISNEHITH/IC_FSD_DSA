import java.util.*;

public class s7q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine().toLowerCase();
        String[] words = sentence.replaceAll("[^a-z0-9\\s]", "").split("\\s+");
        
        Map<String, Integer> freq = new HashMap<>();
        String bestWord = "";
        int maxCount = 0;
        
        for (String w : words) {
            if (w.isEmpty()) continue;
            int count = freq.getOrDefault(w, 0) + 1;
            freq.put(w, count);
            
            if (count > maxCount || (count == maxCount && w.compareTo(bestWord) < 0)) {
                maxCount = count;
                bestWord = w;
            }
        }
        
        System.out.println(bestWord);
        sc.close();
    }
}
