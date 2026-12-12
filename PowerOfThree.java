/**
 * Approach: Iterative Multiplication
 *
 * 1. If n <= 0, return false because powers of three
 *    cannot be zero or negative.
 *
 * 2. Initialize ans = 1 (3^0).
 *
 * 3. Repeatedly multiply ans by 3 until ans >= n.
 *
 * 4. If ans == n, return true; otherwise, return false.
 *
 * Time Complexity: O(log₃ N)
 * Space Complexity: O(1)
 */

public class PowerOfThree {
    public static boolean isPowerOfThree(int n) {
        if(n <= 0) {
            return false;
        }

        long ans = 1;

        while(ans < n) {
            ans = ans * 3;
        }

        return ans == n;
    }

    public static void main(String[] args) {
        int n = 27;

        System.out.println(isPowerOfThree(n));
    }
}
