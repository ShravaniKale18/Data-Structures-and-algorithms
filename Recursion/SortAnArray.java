package Recursion;

import java.util.Arrays;

/** 
 * Approach: Recursion + divide & conquer
 * 
 * Time complexity: O(n log n)
 * Space Complexity: O(n)
 */

public class SortAnArray {
    public static int[] sortArray(int[] nums) {

        int start = 0;
        int end = nums.length - 1;

        mergeSort(nums, start, end);
        return nums;
    }

    public static void mergeSort(int[] arr, int start, int end) {

        if (start >= end) {
            return;
        }

        int mid = start + (end - start) / 2;

        mergeSort(arr, start, mid);
        mergeSort(arr, mid + 1, end);
        merge(arr, start, mid, end);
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
        int[] arr = {1, 4, 2, 5, 6, 10, 0};

        sortArray(arr);

        System.out.println(Arrays.toString(arr));
    }
}
