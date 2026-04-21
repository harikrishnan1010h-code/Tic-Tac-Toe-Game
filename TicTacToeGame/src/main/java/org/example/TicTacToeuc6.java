public class TicTacToeuc6{

    // Initialize the board
    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        // UC6: Places a sample move at the top-left corner
        placeMove(0, 0, 'X');

        // Print the value at that position to verify
        System.out.println("Board at [0][0]: " + board[0][0]);
    }

    /**
     * Updates the board by placing the given symbol at
     * the specified row and column.
     * @param row Target row (0-2)
     * @param col Target column (0-2)
     * @param symbol The player's symbol ('X' or 'O')
     */
    static void placeMove(int row, int col, char symbol) {
        // Access the specific "slot" in the 2D array and assign the symbol
        board[row][col] = symbol;
    }
}