import java.util.Random;

class Tic_Tac_ToeApp {

    // Reuse UC4: slot → row, col
    public static int[] convertToIndex(int slot) {
        int index = slot - 1;
        int row = index / 3;
        int col = index % 3;
        return new int[]{row, col};
    }

    // Reuse UC5: validation
    public static boolean isValidMove(char[][] board, int row, int col) {
        return (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ');
    }

    // Reuse UC6: update
    public static void updateBoard(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // UC7: Computer move
    public static void makeComputerMove(char[][] board, char symbol) {

        Random random = new Random();
        int slot;
        int row, col;

        // Loop until valid move found
        while (true) {

            slot = random.nextInt(9) + 1; // 1–9
            int[] pos = convertToIndex(slot);

            row = pos[0];
            col = pos[1];

            if (isValidMove(board, row, col)) {
                updateBoard(board, row, col, symbol);
                System.out.println("Computer chose slot: " + slot);
                break;
            }
        }
    }

    // Utility to display board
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
            {'X', ' ', ' '},
            {' ', 'O', ' '},
            {' ', ' ', ' '}
        };

        makeComputerMove(board, 'O');

        printBoard(board);
    }
}