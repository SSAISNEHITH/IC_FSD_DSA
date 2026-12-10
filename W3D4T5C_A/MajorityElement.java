public class MajorityElement {
    public static int findMajority(int[] arr) {
        int candidate = 0, count = 0;
        for (int num : arr) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }

        int freq = 0;
        for (int num : arr) {
            if (num == candidate) freq++;
        }
        return (freq > arr.length / 2) ? candidate : -1;
    }

    public static void main(String[] args) {
        int[] arr = {2, 2, 1, 1, 1, 2, 2};
        System.out.println(findMajority(arr));
    }
}
