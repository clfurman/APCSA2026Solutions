public class GameBoard {
    private Space[][] board;

    public GameBoard() {
        board = new Space [4][5];
        board[0][0] = new Space ("orange", 100);
        board[0][1] = new Space ("red", 100);
        board[0][2] = new Space ("blue", 500);
        board[0][3] = new Space ("green", 500);
        board[0][4] = new Space ("red", 100);


        board[1][0] = new Space ("orange", 100);
        board[1][1] = new Space ("red", 100);
        board[1][2] = new Space ("blue", 500);
        board[1][3] = new Space ("green", 500);
        board[1][4] = new Space ("red", 100);

        board[2][0] = new Space ("red", 200);
        board[2][1] = new Space ("red", 300);
        board[2][2] = new Space ("red", 100);
        board[2][3] = new Space ("red", 200);
        board[2][4] = new Space ("red", 200);

        board[3][0] = new Space ("orange", 100);
        board[3][1] = new Space ("red", 100);
        board[3][2] = new Space ("blue", 500);
        board[3][3] = new Space ("green", 500);
        board[3][4] = new Space ("red", 100);
    }

    public int getPointsForRow(int targetRow) {
        int score = board[targetRow][0].getPoints();
        String color = board[targetRow][0].getColor();

        boolean isSameColor = true;

        for (int col = 1; col < board[targetRow].length; col++) {
            score += board[targetRow][col].getPoints();
            String currColor = board[targetRow][col].getColor();

            if(!currColor.equals(color)) {
                isSameColor = false;
            }
        }
        if (isSameColor) {
            score *= 2; 
        }
        return score;
    }
}