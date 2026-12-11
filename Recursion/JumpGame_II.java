package Recursion;

/**
 * Approach: Recursion
 *
 * 1. Start from index 0 and explore all possible jumps from the current index.
 *
 * 2. Recursively calculate the minimum jumps required to reach the last
 *    index from every reachable position.
 *
 * 3. Add 1 to the recursive result to count the current jump.
 *
 * 4. Compare the number of jumps from all possible paths and return
 *    the minimum.
 *
 * 5. If the last index is reached, return 0 because no further jumps
 *    are required.
 *
 * Time Complexity: Exponential (O(2^n) upper bound)
 * Space Complexity: O(n) - Recursion stack
 */

public class JumpGame_II{
    public static int jump(int[] nums) {
        int index = 0;
        int ans = solve(nums, index);

        return ans;
    }

    public static int solve(int[] nums, int index) {
        if(index == nums.length - 1) {
            return 0; //no jumps requires
        }

        if(index >= nums.length) {
            return Integer.MAX_VALUE;
        }

        int minJumps = Integer.MAX_VALUE;

        for (int jump =1; jump <= nums[index]; jump++) {
            int jumps = solve(nums, index + jump);

            if (jumps != Integer.MAX_VALUE) {
                jumps += 1;
                minJumps = Math.min(minJumps, jumps);
            }
        }

        return minJumps;
    }


    public static void main(String[] args) {
        int[] nums = {2,3,1,1,4};
        System.out.println(jump(nums));
    }
}