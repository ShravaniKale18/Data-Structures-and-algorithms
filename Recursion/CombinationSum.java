package Recursion;

import java.util.ArrayList;
import java.util.List;

/** 
 * Approach: Recursion + backtracking
 * 
 * Time complexity: O(2^t * k), where t is the target value and k is the average length of the combination.
 * Space complexity: O(k * x), where k is the average length of the combination and x is the number of combinations.
 */

public class CombinationSum {

    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        int index = 0;

        solve(candidates, target, index, subset, ans);

        return ans;
    }

    public static void solve(int[] candidates, int target, int index, List<Integer> subset, List<List<Integer>> ans) {
        if (target < 0) {
            return;
        }

        if(target == 0) {
            ans.add(new ArrayList<>(subset));
            return;
        }

        if(index >= candidates.length) {
            return;
        }

        int current = candidates[index];
        subset.add(current);

        solve(candidates, target - current, index, subset, ans);

        //backtracting
        subset.remove(subset.size() - 1);
        solve(candidates, target, index + 1, subset, ans);
    }
    public static void main(String[] args) {
        int[] candidates = {2, 3, 6, 7};
        int target = 7;

        List<List<Integer>> ans = combinationSum(candidates, target);
        System.out.println(ans);
    }
}
