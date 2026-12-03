import java.util.Scanner;

public class QP3Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element: ");
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            boolean repeated = false;

            for (int k = 0; k < i; k++) {
                if (arr[k] == arr[i]) {
                    repeated = true;
                    break;
                }
            }

            if (!repeated) {
                int count = 0;

                for (int j = 0; j < n; j++) {
                    if (arr[j] == arr[i]) {
                        count++;
                    }
                }

                System.out.println(arr[i] + " -> " + count + " times");
            }
        }

        sc.close();
    }
}
