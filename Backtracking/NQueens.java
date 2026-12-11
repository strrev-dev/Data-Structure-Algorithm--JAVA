public class NQueens {

    static int count = 0; // Tracks total valid ways across all recursive branches

    // Checks if placing a queen at board[row][col] is safe
    public static boolean isSafe(char[][] board, int row, int col) {
        // 1. Vertical up
        for (int i = row - 1; i >= 0; i--) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }

        // 2. Diagonal up-left
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        // 3. Diagonal up-right
        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        return true;
    }

    // 1. ALL WAYS + 2. COUNT WAYS
    public static void nQueensAllWays(char[][] board, int row) {
        // Base Case: All rows have a queen placed safely
        if (row == board.length) {
            count++;
            printBoard(board);
            return;
        }

        // Try placing a queen in each column of the current row
        for (int j = 0; j < board.length; j++) {
            if (isSafe(board, row, j)) {
                board[row][j] = 'Q';           // Choose
                nQueensAllWays(board, row + 1); // Explore
                board[row][j] = 'x';           // Unchoose (backtrack)
            }
        }
    }

    // 3. PRINT ONE SOLUTION (stops as soon as one valid board is found)
    public static boolean nQueensOneSolution(char[][] board, int row) {
        // Base Case: Found a complete valid arrangement
        if (row == board.length) {
            return true;
        }

        for (int j = 0; j < board.length; j++) {
            if (isSafe(board, row, j)) {
                board[row][j] = 'Q'; // Choose
                if (nQueensOneSolution(board, row + 1)) {
                    return true; // Propagate true up so we don't overwrite or keep searching
                }
                board[row][j] = 'x'; // Unchoose (backtrack) if this path didn't lead to a full solution
            }
        }

        return false; // No valid column in this row
    }

    public static void printBoard(char[][] board) {
        System.out.println("----- chess board -----");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int n = 4;
        char[][] board = new char[n][n];

        // Initialize empty board
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = 'x';
            }
        }

        // --- All Ways & Count Ways ---
        count = 0;
        nQueensAllWays(board, 0);
        System.out.println("Total ways to solve N Queens (N = " + n + "): " + count);

        // --- Print One Solution (reset board first) ---
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = 'x';
            }
        }

        System.out.println("\n--- One Solution Check ---");
        if (nQueensOneSolution(board, 0)) {
            System.out.println("Solution is possible:");
            printBoard(board);
        } else {
            System.out.println("Solution is NOT possible for N = " + n);
        }
    }
}
