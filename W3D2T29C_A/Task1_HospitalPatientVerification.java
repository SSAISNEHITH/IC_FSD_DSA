import java.util.Arrays;
import java.util.Scanner;

public class Task1_HospitalPatientVerification {
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        // Sample sorted patient IDs
        int[] patientIds = {1002, 1015, 1023, 1045, 1089, 1120, 1156};
        int searchId = 1045;

        // Ensure the array is sorted before binary search
        Arrays.sort(patientIds);

        int index = binarySearch(patientIds, searchId);
        if (index != -1) {
            System.out.println("Patient ID " + searchId + " exists at index: " + index);
        } else {
            System.out.println("Patient ID " + searchId + " does not exist.");
        }
    }
}
