package Recursion;

import java.util.ArrayList;
import java.util.List;

public class Subsets {

    /** 
     * Approach:
     * 1. Use recursion to generate all possible subsets of the given array.
     * 2. Maintain a list to store the current subset and a list to store all
     *    subsets.
     * 3. At each step, decide whether to include the current element in the subset
     *    or not, and recursively call the function for the next index.
     * 4. When the index reaches the length of the array, add the current subset
     *    to the list of all subsets.   
     * 
     * Time Complexity : O(2^N)
     * Space Complexity : O(N) for recursion stack
     */
    public static List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        int index = 0;

        solve(nums, index, subset, ans);

        return ans;
    }

    public static void solve(int[] nums, int index, List<Integer> subset, List<List<Integer>> ans) {
        if (index >= nums.length) {
            ans.add(new ArrayList<>(subset));
            return;
        }

        int current = nums[index];
        subset.add(current);
        solve(nums, index + 1, subset, ans);

        //backtracking
        subset.remove(subset.size() - 1);
        solve(nums, index + 1, subset, ans);
    }


    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        List<List<Integer>> ans = subsets(nums);
        System.out.println(ans);
    }
}
