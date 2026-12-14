package Recursion;

import java.util.*;

public class GenerateParenthesis {

    static ArrayList<String> generateParenthesis(int n) {
        int open = 0;
        int close = 0;
        String str = "";
        ArrayList<String> ans = new ArrayList<>();

        solve(n, open, close, str, ans);

        return ans;
    }

    public static void solve(int n, int open, int close, String str, ArrayList<String> ans) {
        if(open == n && close == n) {
            ans.add(str);
            return;
        }

        if(open < n) {
            solve(n, open + 1, close, str + "(", ans);
        }

        if(close < open) {
            solve(n, open, close + 1, str + ")", ans);
        }
    }
    public static void main(String[] args) {
        int n = 3;
        ArrayList<String> result = generateParenthesis(n);
        System.out.println(result);
    }
}
