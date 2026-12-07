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

        HashSet<List<Integer>> set = new HashSet<>();
        List<Integer> subset = new ArrayList<>();
        int index = 0;
        Arrays.sort(nums);

        solve(nums, index, subset, set);

        List<List<Integer>> ans = new ArrayList<>(set);

        return ans;
    }

    public static void solve(int[] nums, int index, List<Integer> subset, HashSet<List<Integer>> set) {
        if(index >= nums.length) {
            set.add(new ArrayList<>(subset));
            return;
        }

        //include
        int current = nums[index];
        subset.add(current);
        solve(nums, index + 1, subset, set);

        //exclude - backtracting
        subset.remove(subset.size() - 1);
        solve(nums, index + 1, subset, set);
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 4, 4, 4, 5, 6};

        SubSetsWithDuplicates obj = new SubSetsWithDuplicates();
        List<List<Integer>> result = obj.subsetsWithDup(nums);
        System.out.println(result);
    }
}
