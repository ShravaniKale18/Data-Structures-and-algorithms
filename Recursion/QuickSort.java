package Recursion;

import java.util.Arrays;

/**
 * Approach: Recursion + Divide and Conquer
 *
 * 1. Select the first element as pivot.
 * 2. Count elements smaller than or equal to pivot.
 * 3. Place pivot at its correct position.
 * 4. Partition elements using two pointers.
 * 5. Recursively sort left and right subarrays.
 *
 * Average TC: O(n log n)
 * Worst TC: O(n^2)
 * SC: O(log n) average recursion stack
 */


public class QuickSort {

    public static void quickSort(int[] arr, int start, int end) {
        if (start >= end) {
            return;
        }

        int pivotIndex = partition(arr, start, end);
        quickSort(arr, start, pivotIndex - 1);
        quickSort(arr, pivotIndex + 1, end);
    }

    public static int partition(int[] arr, int start, int end) {
        
        int pivotElement = arr[start];
        int count = 0;

        for (int i = start + 1; i <= end; i++) {
            if (arr[i] <= pivotElement) {
                count++;
            }
        }

        int correctPosition = start + count;

        int temp = arr[start];
        arr[start] = arr[correctPosition];
        arr[correctPosition]= temp;


        int i = start;
        int j = end;

        while (i < correctPosition && j > correctPosition) {
            while (i < correctPosition && arr[i] <= pivotElement) {
                i++;
            }

            while (j > correctPosition && arr[j] > pivotElement) {
                j--;
            }

            if(i < correctPosition && j > correctPosition) {
                temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        return correctPosition;
    }
    public static void main(String[] args) {
        int[] arr = {8, 5, 4, 1, 2, 3, 10};

        quickSort(arr, 0, arr.length - 1);

        System.out.println(Arrays.toString(arr));
    }
}
