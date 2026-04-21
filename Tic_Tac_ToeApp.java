class Tic_Tac_ToeApp {

    static char[][] board = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}
    };

    static char currentPlayer = 'X';

    public static void updateBoard(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    public static boolean isValidMove(int row, int col) {
        return (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ');
    }

    public static int[] getNextMove() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }

    public static boolean checkWin(char symbol) {
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) ||
                (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol)) {
                return true;
            }
        }

        // Diagonals
        if ((board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) ||
            (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol)) {
            return true;
        }

        return false;
    }

    // Check draw
    public static boolean isDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    // Switch turns
    public static void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    // Display board
    public static void printBoard() {
        for (int i = 0; i < 3; i++) {
            System.out.println(board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
        }
        System.out.println();
    }

    public static void main(String[] args) {

        boolean gameRunning = true;

        while (gameRunning) {

            int[] move = getNextMove();
            int row = move[0];
            int col = move[1];

            if (isValidMove(row, col)) {

                updateBoard(row, col, currentPlayer);
                printBoard();

                // Check win
                if (checkWin(currentPlayer)) {
                    System.out.println("Player " + currentPlayer + " wins! 🎉");
                    gameRunning = false;
                }
                // Check draw
                else if (isDraw()) {
                    System.out.println("Game is a draw!");
                    gameRunning = false;
                }
                // Continue game
                else {
                    switchPlayer(); // Alternate turns
                }
            }
        }
    }
}