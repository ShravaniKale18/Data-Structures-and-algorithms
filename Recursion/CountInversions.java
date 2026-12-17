package Recursion;

/**
 * Approach: Recursion + Divide and Conquer (Merge Sort)
 *
 * Time Complexity: O(n log n)
 * Auxiliary Space: O(n)
 * Recursion Stack: O(log n)
 */

public class CountInversions {

    public static long inversionCount(int arr[]) {
        int[] temp = new int[arr.length];

        return mergeSort(arr, temp, 0, arr.length - 1);
    }

    public static long mergeSort(int[] arr, int[] temp, int start, int end) {

        if (start >= end) {
            return 0;
        }

        int mid = start + (end - start) / 2;

        long leftCount = mergeSort(arr, temp, start, mid);
        long rightCount = mergeSort(arr, temp, mid + 1, end);
        long mergeCount = merge(arr, temp, start, mid, end);

        return leftCount + rightCount + mergeCount;
    }

    public static long merge(int[] arr, int[] temp, int start, int mid, int end) {

        int i = start;
        int j = mid + 1;
        int idx = start;

        long count = 0;

        while (i <= mid && j <= end) {

            if (arr[i] <= arr[j]) {
                temp[idx++] = arr[i++];
            } else {
                temp[idx++] = arr[j++];

                count += mid - i + 1;
            }
        }

        while (i <= mid) {
            temp[idx++] = arr[i++];
        }

        while (j <= end) {
            temp[idx++] = arr[j++];
        }

        for (int k = start; k <= end; k++) {
            arr[k] = temp[k];
        }

        return count;
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 1, 3, 5};

        long inversions = inversionCount(arr);
        System.out.println(inversions);
    }
}
