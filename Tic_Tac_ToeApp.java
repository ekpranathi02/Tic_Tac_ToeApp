class Tic_Tac_ToeApp {

    // Method to check if game is a draw
    public static boolean isDraw(char[][] board) {

        // Traverse entire board
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                // If any cell is empty → not a draw
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }

        return true; // No empty cells → draw
    }

    public static void main(String[] args) {

        char[][] board = {
            {'X', 'O', 'X'},
            {'X', 'O', 'O'},
            {'O', 'X', 'X'}
        };

        if (isDraw(board)) {
            System.out.println("Game is a draw!");
        } else {
            System.out.println("Moves still possible.");
        }
    }
}