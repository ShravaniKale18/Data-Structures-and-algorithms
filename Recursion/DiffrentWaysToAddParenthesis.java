package Recursion;

import java.util.ArrayList;
import java.util.List;

/**
 * Approach: Recursion + Divide and Conquer
 *
 * Time Complexity: O(n * 4^n) upper bound
 * Space Complexity: O(4^n) for stored intermediate results,
 *                   excluding the recursion stack.
 */

public class DiffrentWaysToAddParenthesis {

    public static List<Integer> diffWaysToCompute(String expression) {
        boolean flag = false;

        for (int i = 0; i < expression.length(); i++) {

            char ch = expression.charAt(i);
            if (ch == '+' || ch == '*' || ch == '-') {
                flag = true;
            }
        }

        if (!flag) {
            List<Integer> temp = new ArrayList<>();
            temp.add(Integer.parseInt(expression));
            return temp;
        }

        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);
            if (ch == '+' || ch == '*' || ch == '-') {
                String leftPart = expression.substring(0, i);
                String rightPart = expression.substring(i + 1);

                List<Integer> left = diffWaysToCompute(leftPart);
                List<Integer> right = diffWaysToCompute(rightPart);

                for(int a: left) {
                    for(int b: right) {
                        if (ch == '+') {
                            ans.add(a + b);
                        }else if(ch == '-') {
                            ans.add(a - b);
                        }else if(ch == '*') {
                            ans.add(a * b);
                        }
                    }
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        String expression = "2*3-4*5";

        List<Integer> ans = diffWaysToCompute(expression);
        System.out.println(ans);
    }
}
