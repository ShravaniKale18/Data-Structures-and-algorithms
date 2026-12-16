/**
 * Approach: Brute-force traversal with boolean arrays
 *
 * 1. Create two boolean 2D arrays to track visited numbers
 *    in each row and column.
 *
 * 2. Traverse every element and convert its value into a
 *    zero-based index using matrix[row][col] - 1.
 *
 * 3. If the number is already present in the corresponding
 *    row or column, return false.
 *
 * 4. Otherwise, mark the number as visited in both arrays.
 *
 * 5. If all elements are processed without duplicates,
 *    return true.
 *
 * Time Complexity: O(n²)
 * Space Complexity: O(n²)
 */

public class CheckRowColumnContainsNum {

    public boolean checkValid(int[][] matrix) {
        return solve(matrix);
    }

    public boolean solve(int[][] matrix) {

        int n = matrix.length;

        boolean[][] rows = new boolean[n][n];
        boolean[][] cols = new boolean[n][n];
        
        for(int row = 0; row < n; row++) {
            for(int col = 0;  col < n; col++) {

                int num = matrix[row][col] - 1;

                if(rows[row][num] || cols[col][num]) {
                    return false;
                }

                rows[row][num] = true;
                cols[col][num] = true;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        
    }
}
