
/**
 * Approach: Iterative Multiplication
 *
 * 1. If n <= 0, return false because powers of three
 *    cannot be zero or negative.
 *
 * 2. Initialize ans = 1 (4^0).
 *
 * 3. Repeatedly multiply ans by 4 until ans >= n.
 *
 * 4. If ans == n, return true; otherwise, return false.
 *
 * Time Complexity: O(log4 N)
 * Space Complexity: O(1)
 */

public class PowerOfFour {

    public static boolean isPowerOfFour(int n) {
        if(n <= 0) {
            return false;
        }

        long ans = 1;

        while(ans < n) {
            ans = ans * 4;
        }

        return n == ans;
    }
    public static void main(String[] args) {
        int n = 16;

        System.out.println(isPowerOfFour(n));
    }
}
