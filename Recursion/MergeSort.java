package Recursion;

import java.util.Arrays;

/**
 * MergeSort - Recursion
 *
 * Approach: Divide and Conquer + Recursion
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(n)
 */

public class MergeSort {

    public static void mergeSort(int[] nums, int start, int end) {
        if(start >= end) {
            return;
        }

        int mid = start + (end - start) / 2;

        mergeSort(nums, start, mid);
        mergeSort(nums, mid + 1, end);
        merge(nums, start, mid, end);
    }

    public static void merge(int[] arr, int start, int mid, int end) {
        int[] ansArr = new int[arr.length];
        int idx = start;
        int i = start;
        int j = mid + 1;

        while(i <= mid && j <= end) {
            if (arr[i] < arr[j]) {
                ansArr[idx++] = arr[i++];
            }else{
                ansArr[idx++] = arr[j++];
            }
        }

        while(i <= mid) {
            ansArr[idx++] = arr[i++];   
        }

        while (j <= end) {
            ansArr[idx++] = arr[j++];
        }

        for (int k = start; k <= end; k++) {
            arr[k] = ansArr[k];
        }
    }
    public static void main(String[] args) {
        int[] nums = {3, 4, 2, 1, 7, 6, 8, 5};
        int start = 0;
        int end = nums.length - 1;

        mergeSort(nums, start, end);

        System.out.println(Arrays.toString(nums));
    }
}
