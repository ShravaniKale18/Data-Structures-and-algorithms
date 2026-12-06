/**
 * Approach:
 * 1. Initialize two variables: start and maxLength.
 * 2. Iterate through each character of the string.
 * 3. Consider both odd and even length palindrome centers.
 * 4. Expand outward while characters on both sides match.
 * 5. Update the starting index and maximum length whenever
 *    a longer palindrome is found.
 * 6. Return the longest palindromic substring.
 *
 * Time Complexity: O(n^2)
 * Space Complexity: O(1)
 */

public class LongestPalindromeSubString {

    static int maxLength = 0;
    static int start = 0;

    static public String palindromeSubstring(String s) {

        maxLength = 0;
        start = 0;

        for (int i = 0; i < s.length(); i++) {
            expand(s, i, i);
            expand(s, i, i + 1);
        }

        return s.substring(start, start + maxLength);
    }

    static public void expand(String s, int left, int right) {

        while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {

            int currLength = right - left + 1;

            if(currLength > maxLength) {
                maxLength = currLength;
                start = left;
            }

            left--;
            right++;
        }
    }

    public static void main(String[] args) {
        String s = "babbaaabb";

        String ans = palindromeSubstring(s);

        System.out.println("Longest palindrome Substring: " +ans);
    }
}
