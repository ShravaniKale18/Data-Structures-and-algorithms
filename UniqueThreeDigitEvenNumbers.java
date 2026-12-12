import java.util.HashSet;

public class UniqueThreeDigitEvenNumbers {

    public static int totalNumbers(int[] digits) {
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

        return set.size();
    }

    public static void main(String[] args) {
        int[] digits = {1, 2, 3, 0};

        System.out.println(totalNumbers(digits));
    }
}
