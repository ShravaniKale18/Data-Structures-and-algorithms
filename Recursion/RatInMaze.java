package Recursion;

import java.util.ArrayList;

/** 
 * Approach: Recursion + Backtracking
 * 
 * Time Complexity: O(4^(n^2))
 * Space Complexity: O(n^2) + O(n^2) ~ O(n^2)
 */

public class RatInMaze {
    public static ArrayList<String> ratInMaze(int[][] maze) {

        if (maze[0][0] == 0) {
            return new ArrayList<>();
        }

        int n = maze.length;
        ArrayList<String> ans = new ArrayList<>();
        String path = "";
        int row = 0;
        int col = 0;
        boolean[][] visited = new boolean[n][n];

        solve(maze, n, visited, row, col, path, ans);

        return ans;
    }

    public static void solve(int[][] maze, int n, boolean[][] visited, int row, int col, String path, ArrayList<String> ans) {
        if (row < 0 || col < 0 || row >= n || col >= n) {
            return;
        }

        if (maze[row][col] == 0 || visited[row][col] == true) {
            return;
        }

        if (row == n - 1 && col == n - 1) {
            ans.add(path);
            return;
        }

        visited[row][col] = true;

        //recursive calls

        //down
        solve(maze, n, visited, row + 1, col, path + 'D', ans);
        //left
        solve(maze, n, visited, row, col - 1, path + 'L', ans);
        //right
        solve(maze, n, visited, row, col + 1, path + 'R', ans);
        //up
        solve(maze, n, visited, row - 1, col, path + 'U', ans);

        //backtrack
        visited[row][col] = false;
    }

    public static void main(String[] args) {
        int[][] maze = {
                {1, 0, 0, 0},
                {1, 1, 0, 1},
                {1, 1, 0, 0},
                {0, 1, 1, 1}
        };

        ArrayList<String> paths = ratInMaze(maze);

        System.out.println("Paths from source to destination:");
        for (String path : paths) {
            System.out.println(path);
        }
    }
}
