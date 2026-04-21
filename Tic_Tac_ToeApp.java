class Tic_Tac_ToeApp {

    // Method to validate the move
    public static boolean isValidMove(char[][] board, int row, int col) {

        // Boundary checking (0–2)
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        // Check if cell is empty
        if (board[row][col] != ' ') {
            return false;
        }

        return true; // Move is valid
    }

    public static void main(String[] args) {

        // Sample 3x3 board initialized with empty spaces
        char[][] board = {
            {' ', ' ', ' '},
            {' ', 'X', ' '},
            {' ', ' ', ' '}
        };

        int row = 1;
        int col = 1;

        if (isValidMove(board, row, col)) {
            System.out.println("Valid Move ✅");
        } else {
            System.out.println("Invalid Move ❌");
        }
    }
}