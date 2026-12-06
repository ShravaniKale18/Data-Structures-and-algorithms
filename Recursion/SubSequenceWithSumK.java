package Recursion;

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
