package Recursion;

import java.util.ArrayList;
import java.util.List;

/** 
 * Approach: Recursion + Backtracking
 * 
 * Time Complexity: O(2^n)
 * Space Complexity: O(n)
 */

public class CombinationSum_III {
    public static List<List<Integer>> combinationSum3(int k, int target) {
        
        List<Integer> subset = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        int index = 1;

        solve(k, target, index, subset, ans);
        
        return ans;
    }

    public static void solve(int k, int target, int index, List<Integer> subset, List<List<Integer>> ans) {
        if (target < 0) {
            return;
        }

        if(target == 0 && k == 0) {
            ans.add(new ArrayList<>(subset));
            return;
        }

        if(index > 9) {
            return;
        }

        //include
        subset.add(index);
        solve(k - 1, target - index, index + 1, subset, ans);

        //exclude
        subset.remove(subset.size() - 1);
        solve(k, target, index + 1, subset, ans);
    }

    public static void main(String[] args) {
        int k = 3, n = 7;

        List<List<Integer>> ans = combinationSum3(k, n);
        System.out.println(ans);
    }
}
