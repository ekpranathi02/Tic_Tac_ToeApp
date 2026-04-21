public class Tic_Tac_ToeApp {
    public static void main(String[] args) {
        // 1. Create a 3x3 2D array of characters
        char[][] board = new char[3][3];

        // 2. Initialization Logic
        // Use nested loops to fill the board with '-'
        for (int i = 0; i < 3; i++) { // Row loop
            for (int j = 0; j < 3; j++) { // Column loop
                board[i][j] = '-';
            }
        }

        // 3. Display Logic
        // Print the board to the console in a readable format
        System.out.println("Current Game Board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // Print the character followed by a space
                System.out.print(board[i][j] + " ");
            }
            // After each row is printed, move to the next line
            System.out.println();
        }
    }
}