import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Scanner;

public class s5q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter K: ");
        int k = sc.nextInt();

        // Store distinct elements
        HashSet<Integer> distinct = new HashSet<>();
        for (int num : arr) {
            distinct.add(num);
        }

        // Min-Heap of size K to avoid sorting the entire array
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : distinct) {
            minHeap.add(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        if (minHeap.size() == k) {
            System.out.println(minHeap.peek());
        } else {
            System.out.println("Not enough distinct elements");
        }
        sc.close();
    }
}
