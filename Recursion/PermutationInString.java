package Recursion;

import java.util.ArrayList;
import java.util.Collections;
/** 
 * Approach: Recursion + Backtracking
 * Time Complexity: O(n!)
 * Space Complexity: O(n)
 */

public class PermutationInString {
    public static ArrayList<String> generatePermutations(String str) {
        ArrayList<String> ans = new ArrayList<>();

        solve(str, "", ans);

        Collections.sort(ans);

        return ans;

	}

    public static void solve(String str, String ansString, ArrayList<String> ans) {
        if(str.length() == 0) {
            ans.add(ansString);
            return;
        }

        for(int i = 0;i < str.length(); i++) {
            char ch = str.charAt(i);

            String remainingString = str.substring(0, i) + str.substring(i + 1);

            solve(remainingString, ansString + ch, ans);
        }

    }

    public static void main(String[] args) {
        String s = "abc";
        ArrayList<String> ans = generatePermutations(s);

        System.out.println(ans);
    }
}
