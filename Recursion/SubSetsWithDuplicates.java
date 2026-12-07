package Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

/** 
 * Approach:
 * 1. Use recursion to generate all possible subsets of the given array.
 * 2. Maintain a list to store the current subset and a HashSet to store all
 *    unique subsets.
 * 3. At each step, decide whether to include the current element in the subset
 *    or not, and recursively call the function for the next index.
 * 4. When the index reaches the length of the array, add the current subset
 *    to the HashSet to ensure uniqueness.
 * 5. Convert the HashSet to a List and return it as the final result.
 * 
 * Time Complexity : O(2^N)
 * Space Complexity : O(N) for recursion stack and O(2^N) for storing unique subsets
 */

public class SubSetsWithDuplicates {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        int index = 0;
        Arrays.sort(nums); // Sort the array to handle duplicates

        solve(nums, index, subset, ans);


        return ans;
    }

    public static void solve(int[] nums, int index, List<Integer> subset, List<List<Integer>> ans) {
        if(index >= nums.length) {
            ans.add(new ArrayList<>(subset));
            return;
        }

        //include
        int current = nums[index];
        subset.add(current);
        solve(nums, index + 1, subset, ans);

        //exclude - backtracting
        subset.remove(subset.size() - 1);

        while(index + 1 < nums.length && nums[index] == nums[index + 1]) {
            index++;
        }

        solve(nums, index + 1, subset, ans);
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 2};

        SubSetsWithDuplicates obj = new SubSetsWithDuplicates();
        List<List<Integer>> result = obj.subsetsWithDup(nums);
        System.out.println(result);
    }
}
