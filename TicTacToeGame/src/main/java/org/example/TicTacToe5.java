public class TicTacToe5{

    static char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
    };

    public static void main(String[] args) {
        // Testing the validation logic with row 1, col 1 (the center)
        System.out.println("Is move (1,1) valid? " + isValidMove(1, 1));
    }

    /**
     * Checks if the given row and column are within bounds
     * and if the target cell is empty.
     * @param row Row index (0-2)
     * @param col Column index (0-2)
     * @return true if valid, false otherwise.
     */
    static boolean isValidMove(int row, int col) {
        // 1. Boundary Checking: Must be between 0 and 2
        if (row >= 0 && row < 3 && col >= 0 && col < 3) {

            // 2. Cell Occupancy Check: Must contain the empty placeholder '-'
            if (board[row][col] == '-') {
                return true; // The move is perfectly valid
            }
        }

        // If any condition fails, the move is invalid
        return false;
    }
}