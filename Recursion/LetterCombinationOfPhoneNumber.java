package Recursion;

import java.util.ArrayList;
import java.util.List;

/** 
 * Approach: Backtracking
 * 
 * Time Complexity: O(3^N * 4^M) where N is the number of digits in the input that maps to 3 letters and M is the number of digits in the input that maps to 4 letters.
 * Space Complexity: O(N) where N is the length of the input digits.
 */

public class LetterCombinationOfPhoneNumber {

    public static List<String> letterCombinations(String digits) {

        String[] mapping = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        StringBuilder output = new StringBuilder();
        List<String> ans = new ArrayList<>();
        int index = 0;

        solve(digits, index, mapping, output, ans);

        return ans;
    }

    public static void solve(String digits, int index, String[] mapping, StringBuilder output, List<String> ans) {
        if (index >= digits.length()) {
            ans.add(output.toString());
            return;
        }

        int value = digits.charAt(index) - '0';
        String mappedString = mapping[value];

        for (int i = 0; i < mappedString.length(); i++) {
            char ch = mappedString.charAt(i);
            output.append(ch);

            solve(digits, index + 1, mapping, output, ans);

            //backtrack
            output.deleteCharAt(output.length() - 1);
        }
    }


    public static void main(String[] args) {
        String digits = "23";
        List<String> ans = letterCombinations(digits);
        System.out.println(ans);
    }
}
