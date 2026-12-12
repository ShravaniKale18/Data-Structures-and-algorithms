import java.util.Arrays;
import java.util.HashSet;

/** 
 * Time Complexity: O(n lon n + n^3)
 * Space Complexity: O(n) - for hashset and ans array
 */
public class FindThreeDigitEvenNum {
    public static int[] findEvenNumbers(int[] digits) {

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < digits.length; i++) {
            for (int j = 0; j < digits.length; j++) {
                for (int k = 0; k < digits.length; k++) {
                    if (i != j && j != k && i != k) {
                        if (digits[i] != 0 && digits[k] % 2 == 0) {
                            int num = digits[i] * 100 + digits[j] * 10 + digits[k];
                            set.add(num);
                        }
                    }
                }
            }
        }

        int[] ans = new int[set.size()];
        int index = 0;

        for(int num: set){
            ans[index++] = num;
        }

        Arrays.sort(ans);

        return ans;
    }

    public static void main(String[] args) {
        int[] digits = {1, 2, 3, 0};

        int[] ans = findEvenNumbers(digits);

        System.out.println(Arrays.toString(ans));
    }
}
