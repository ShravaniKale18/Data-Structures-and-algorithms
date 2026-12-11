package Recursion;

import java.util.ArrayList;
import java.util.List;

/** 
 * Time Complexity : O(N!)
 * Space Complexity : O(N^2)
 */

public class NQueens {
    public static List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];
        int row = 0;
        List<List<String>> ans = new ArrayList<>();
        List<String> output = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }

        solve(n, row, board, output, ans);

        return ans;
    }

    public static void solve(int n, int row, char[][] board, List<String> output, List<List<String>> ans) {
        //base case
        if (row == n) {
            ans.add(new ArrayList<>(output));
            return;
        }

        //check each column
        for(int col = 0; col < n; col++) {
            if(isSafe(n, row, col, board)) {

                //place Q at the correct/safe position
                board[row][col] = 'Q';
                output.add(new String(board[row]));

                //recursive call
                solve(n, row + 1, board, output, ans);

                //backtrack
                board[row][col] = '.';
                output.remove(output.size() - 1);
            }
        }

    }

    static boolean isSafe(int n, int row, int col, char[][] board) {
        //check vertical column

        for(int i = row - 1; i >= 0; i--) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }

        //check upper left diagonal

        int i = row - 1;
        int j = col - 1;

        while(i >= 0 && j >= 0) {
            if (board[i][j] == 'Q') {
                return false;
            }

            i--;
            j--;
        }

        //check upper right diagonal

        i = row - 1;
        j = col + 1;

        while(i >= 0 && j < n) {
            if (board[i][j] == 'Q') {
                return false;
            }

            i--;
            j++;
        }

        return true;
    }

    public static void main(String[] args) {
        int n = 4;
        List<List<String>> ans = solveNQueens(n);

        System.out.println("The total number of ways to place " + n + " queens is: " + ans.size());

        for(List<String> solution : ans) {
            for(String row : solution) {
                System.out.println(row);
            }
            System.out.println();
        }
    }
}
