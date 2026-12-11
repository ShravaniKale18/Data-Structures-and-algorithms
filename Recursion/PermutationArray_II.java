package Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Approach: Recursion + Backtracking
 *
 * 1. Use a visited array to keep track of elements that have already
 *    been selected in the current permutation.
 *
 * 2. Iterate through the input array and select an element if it has
 *    not been visited.
 *
 * 3. Mark the selected element as visited, add it to the output list,
 *    and recursively explore the remaining possibilities.
 *
 * 4. When the output list contains all elements, store a copy of it
 *    in the answer list.
 *
 * 5. Backtrack by removing the last selected element and marking it
 *    as unvisited so it can be used in other permutations.
 * 
 * 6. Skip the current element if it is equal to the previous element
 *    and the previous duplicate has not been selected in the current
 *    recursion path. This prevents duplicate permutations.
 *
 * Time Complexity: O(n * n!)
 * Space Complexity: O(n) auxiliary space
 *                    O(n * n!) including the output list
 */

public class PermutationArray_II {
    public static List<List<Integer>> permuteUnique(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> output = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];

        Arrays.sort(nums);

        solve(nums, visited, output, ans);

        return ans;
    }

    public static void solve(int[] nums, boolean[] visited, List<Integer> output, List<List<Integer>> ans) {
        if (output.size() == nums.length) {
            ans.add(new ArrayList<>(output));
            return ;
        }

        for (int i = 0; i < nums.length; i++) {
            if(i > 0 && nums[i] == nums[i - 1] && !visited[i - 1]) {
                continue;
            }else if(!visited[i]) {
                visited[i] = true;
                int current = nums[i];

                //add to output
                output.add(current);

                //recursive call
                solve(nums, visited, output, ans);

                //backtrack
                output.remove(output.size() - 1);
                visited[i] = false;

            }
        }
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 1};

        List<List<Integer>> ans = permuteUnique(nums);

        System.out.println(ans);
    }
}
