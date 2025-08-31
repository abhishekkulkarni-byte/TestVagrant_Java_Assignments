import java.util.Arrays;

public class SortAnArray {

    public static void sort012(int[] arr) {
        int low = 0, mid = 0, high = arr.length - 1;

        while (mid <= high) {
            switch (arr[mid]) {
                case 0:
                    swap(arr, low, mid);
                    low++;
                    mid++;
                    break;
                case 1:
                    mid++;
                    break;
                case 2:
                    swap(arr, mid, high);
                    high--;
                    break;
            }
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] input1 = {0, 1, 2, 1, 0, 2, 1, 0};
        int[] input2 = {2, 1, 0, 1, 2, 0, 1, 0};

        sort012(input1);
        sort012(input2);

        System.out.println("Sorted Array 1: " + Arrays.toString(input1)); // [0, 0, 0, 1, 1, 1, 2, 2]
        System.out.println("Sorted Array 2: " + Arrays.toString(input2)); // [0, 0, 0, 1, 1, 1, 2, 2]
    }
}
