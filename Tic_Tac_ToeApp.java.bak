class Tic_Tac_ToeApp {

    // Method to update the board
    public static boolean updateBoard(char[][] board, int row, int col, char symbol) {

        // Defensive check (optional if UC5 already handled)
        if (board[row][col] != ' ') {
            return false; // cell already occupied
        }

        board[row][col] = symbol;  // State update
        return true;
    }

    // Utility to print board (for testing)
    public static void printBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };

        int row = 0, col = 2;
        char symbol = 'X';

        boolean updated = updateBoard(board, row, col, symbol);

        if (updated) {
            System.out.println("Board updated successfully");
        } else {
            System.out.println("Update failed");
        }

        printBoard(board);
    }
}