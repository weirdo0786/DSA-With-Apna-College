package Sorting;

public class quickSort {

    public static void quickSort(int arr[], int si, int end) {
        if (si >= end) {
            return;
        }
        // Last element as pivot
        int pidx = partition(arr, si, end);
        quickSort(arr, si, pidx - 1); // Left
        quickSort(arr, pidx + 1, end); // Right
    }
    public static void printarr(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static int partition(int[] arr, int si, int end) {
        int pivot = arr[end];
        int i = si - 1;
        for (int j = si; j < end; j++) {
            if (arr[j] <= pivot) {
                i++;
                // Swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        i++;
        // Place pivot at its correct position
        int temp = arr[end];
        arr[end] = arr[i];
        arr[i] = temp;
        return i;
    }
    public static void main(String[] args) {
        int[] arr = {6, 3, 4, 8, 9, 10, 23, 4, 1, 45};
        quickSort(arr, 0, arr.length - 1);
        printarr(arr);
    }

}