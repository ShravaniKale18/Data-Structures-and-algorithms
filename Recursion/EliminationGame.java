package Recursion;

public class EliminationGame{

    public static int lastRemaining(int n) {

        int head = 1;
        int steps = 1;
        boolean leftToRight = true;

        return solve(n, head, steps, leftToRight);
    }

    public static int solve(int n, int head, int steps, boolean leftToRight) {
        if (n == 1) {
            return head;
        }

        if (leftToRight || n % 2 == 1) {
            head = head + steps;
        }

        n = n / 2;
        steps = steps * 2;

        return solve(n, head, steps, !leftToRight);
    }
    public static void main(String[] args) {
        int n = 9;

        System.out.println(lastRemaining(n));
    }
}