public class DiagonalSum {

    /**
     * Approach: Single Loop
     *
     * 1. Traverse the matrix using a single loop.
     * 2. Add the primary diagonal element using mat[i][i].
     * 3. Add the secondary diagonal element using
     *    mat[i][n - 1 - i].
     * 4. Check i != n - 1 - i to avoid counting the
     *    center element twice.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */

    public static int diagonalSum(int[][] mat) {

        int sum = 0;
        int n = mat.length;

        for (int i = 0; i < n; i++) {
            sum += mat[i][i];

            if (i != n - 1 - i) {
                sum += mat[i][n - 1- i];
            }
        }

        return sum;
    }
    public static void main(String[] args) {
        int[][] mat = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println(diagonalSum(mat));

    }
}
