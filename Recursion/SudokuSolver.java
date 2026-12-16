package Recursion;

/**
 * Approach: Recursion + Backtracking
 *
 * Time Complexity: O(9^K)
 * Space Complexity: O(K)
 *
 * K = Number of empty cells in the Sudoku board.
 */

public class SudokuSolver {
    public static void solveSudoku(char[][] board) {
        
        solve(board);
    }


    public static boolean solve(char[][] board) {

        for(int row = 0; row < 9; row++) {
            for(int col = 0; col < 9; col++) {
                if(board[row][col] == '.') {
                    for(char num = '1'; num <= '9'; num++) {
                        if(isValid(board, row, col, num)) {
                            //place the number
                            board[row][col] = num;

                            //recursive call
                            if(solve(board)) {
                                return true;
                            }
                            //backtrack 
                            board[row][col] = '.';
                        }
                    }

                    return false;
                }
            }
        }
        return true;

    } 


    public static boolean isValid(char[][] board, int row, int col, char num) {
        //check within entrire row

        for(int j = 0; j < 9; j++) {
            if(board[row][j] == num) {
                return false;
            }
        }

        //check column
        for(int i = 0; i < 9; i++) {
            if(board[i][col] == num) {
                return false;
            }
        }

        //check 3*3 grid

        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;

        for(int i = startRow; i < startRow + 3; i++) {
            for(int j = startCol; j < startCol + 3; j++) {
                if(board[i][j] == num) {
                    return false;
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {

        char[][] board = {
            {'5','3','.','.','7','.','.','.','.'},
            {'6','.','.','1','9','5','.','.','.'},
            {'.','9','8','.','.','.','.','6','.'},
            {'8','.','.','.','6','.','.','.','3'},
            {'4','.','.','8','.','3','.','.','1'},
            {'7','.','.','.','2','.','.','.','6'},
            {'.','6','.','.','.','.','2','8','.'},
            {'.','.','.','4','1','9','.','.','5'},
            {'.','.','.','.','8','.','.','7','9'}
        };


        solveSudoku(board);

        // Print solved Sudoku
        for(int i = 0; i < 9; i++) {
            for(int j = 0; j < 9; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}
