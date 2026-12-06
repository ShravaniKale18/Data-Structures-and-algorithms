package Recursion;

import java.util.List;

/** 
 * Approach: Recursion
 * Initialize rowIndex and colIndex to 0.
 * Call the recursive function solve with triangle, rowIndex, and colIndex as arguments.
 * In the solve function, check if rowIndex is equal to the last row index of the
 * triangle. If it is, return the value at triangle[rowIndex][colIndex].
 * Otherwise, recursively call solve for the next row (rowIndex + 1) and the
 * same column (colIndex) to get the minimum path sum for the downward path.
 * Also, recursively call solve for the next row (rowIndex + 1) and the
 * next column (colIndex + 1) to get the minimum path sum for the diagonal path.
 * Calculate the final answer by adding the current triangle value at
 * triangle[rowIndex][colIndex] to the minimum of the downward and diagonal path sums.
 * 
 * Time Complexity: O(2^n), where n is the number of rows in the triangle. In the worst case, we have two choices at each level of recursion, leading to an exponential number of recursive calls.
 * Space Complexity: O(n), where n is the number of rows in the triangle. The
 */

public class TriangleProblem {
    static int minimumTotal(List<List<Integer>> triangle) {
        int rowIndex = 0;
        int colIndex = 0;
        return solve(triangle, rowIndex, colIndex);
    }

    static int solve(List<List<Integer>> triangle, int rowIndex, int colIndex) {
        if(rowIndex == triangle.size() - 1) {
            return triangle.get(rowIndex).get(colIndex);
        }

        int downAns = solve(triangle, rowIndex + 1, colIndex);
        int diagonalAns = solve(triangle, rowIndex + 1, colIndex + 1);

        int finalAns = triangle.get(rowIndex).get(colIndex) + Math.min(downAns, diagonalAns);

        return finalAns;
    }
    public static void main(String[] args) {

        List<List<Integer>> triangle = List.of(
                List.of(2),
                List.of(3, 4),
                List.of(6, 5, 7),
                List.of(4, 1, 8, 3)
        );

        int result = minimumTotal(triangle);
        System.out.println("Minimum path sum: " + result); 
    }
}
