package Recursion;

/** 
 * Approach: Recursion
 * Initialize index and sum to 0.
 * Call the recursive function solve with arr, k, index, and sum as arguments.
 * In the solve function, check if index is greater than or equal to the length of arr  
 * If it is, check if sum is equal to k. If it is, return true; otherwise, return false.
 * Otherwise, recursively call solve for the next index (index + 1) and the sum
 * including the current value (sum + arr[index]) to check if a subsequence with sum k exists.
 * Also, recursively call solve for the next index (index + 1) and the same sum to check if a subsequence with sum k exists without including the current value.
 * Calculate the final answer by taking the logical OR of the results from the include and exclude cases.
 * 
 * Time Complexity: O(2^n)
 * Space Complexity: O(n)
 */

public class SubSequenceWithSumK {
    public static boolean checkSubsequenceSum(int[] arr, int k) {
        // code here
        int index = 0;
        int sum = 0;
        
        boolean ans = solve(arr, k, index, sum);
        
        return ans;
    }
    
    public static boolean solve(int[] arr, int k, int index, int sum) {
        if(index >= arr.length) {
            if(sum == k)
                return true;
            else
                return false;
        }
        
        //include ans
        int currValue = arr[index];
        
        boolean includeAns = solve(arr, k, index + 1, sum + currValue);
        
        //exclude ans
        boolean excludeAns = solve(arr, k, index + 1, sum);
        
        boolean finalAns = includeAns || excludeAns;
        
        return finalAns;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int k = 9;
        
        boolean result = checkSubsequenceSum(arr, k);
        System.out.println("Is there a subsequence with sum " + k + "?: " + result);
    }
}
