package Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/** 
 * Approach: Recursion + backtracking
 * 
 * Time complexity: O(2^t * k), where t is the target value and k is 
 *  the average length of the combination.
 
 * Space complexity: O(k * x), where k is the average length of the 
 *  combination and x is the number of combinations.
 */

public class CombinationSum_II {
    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        int index = 0;

        Arrays.sort(candidates);

        solve(candidates, target, index, subset, ans);

        return ans;
    }

    public static void solve(int[] candidates, int target, int index, List<Integer> subset,List<List<Integer>> ans) {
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

        solve(candidates, target - current, index + 1, subset, ans);

        //backtracting        
        subset.remove(subset.size() - 1);

        while(index < candidates.length - 1 && candidates[index] == candidates[index + 1]) {
            index++;
        }

        solve(candidates, target, index + 1, subset, ans);
    }

    public static void main(String[] args) {
        int[] candidates = {10,1,2,7,6,1,5};
        int target = 8;

        List<List<Integer>> ans = combinationSum2(candidates, target);
        System.out.println(ans);
    }
}
