import java.util.Scanner;

public class QP3Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element: ");
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target: ");
        int target = sc.nextInt();

        int[] pairA = new int[n * n];
        int[] pairB = new int[n * n];
        int pairCount = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == target) {
                    int a = arr[i];
                    int b = arr[j];

                    if (a > b) {
                        int temp = a;
                        a = b;
                        b = temp;
                    }

                    boolean printed = false;

                    for (int k = 0; k < pairCount; k++) {
                        if (pairA[k] == a && pairB[k] == b) {
                            printed = true;
                            break;
                        }
                    }

                    if (!printed) {
                        System.out.println("(" + a + ", " + b + ")");
                        pairA[pairCount] = a;
                        pairB[pairCount] = b;
                        pairCount++;
                    }
                }
            }
        }

        sc.close();
    }
}
