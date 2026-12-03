public class lPiece extends Piece {

    // 0 = standing (starting position), then 1, 2, 3 going clockwise
    private int state = 0;

    // which cell is the pivot (middle of the 3 long bar) in each state
    private static final int[] PIVOT = { 1, 1, 1, 2 };

    public lPiece() {
        xArr[0] = 4;
        yArr[0] = 0;
        xArr[1] = 4;
        yArr[1] = 1;
        xArr[2] = 5;
        yArr[2] = 2;
        xArr[3] = 4;
        yArr[3] = 2;

        type = 'L';
    }

    /*
     * The pivot (the middle of the bar) stays in the same square, so the
     * piece turns around it and never drifts.
     * The cells are numbered so the move order in Piece still works: in a
     * column the upper cell has the smaller number, in a row the left cell
     * has the bigger number.
     *
     * state 0    state 1    state 2    state 3
     *
     * 0          2 1 0      3 0            0
     * 1          3          . 1        3 2 1
     * 3 2                   . 2
     */
    @Override
    public void rotate() {
        turnTo((state + 1) % 4);
    }

    // turn the other way (anticlockwise)
    @Override
    public void revRotate() {
        turnTo((state + 3) % 4);
    }

    private void turnTo(int newState) {

        int pivotX = xArr[PIVOT[state]];
        int pivotY = yArr[PIVOT[state]];

        int[] newX = new int[4];
        int[] newY = new int[4];

        switch (newState) {
            case 0:
                newX[0] = pivotX;     newY[0] = pivotY - 1;
                newX[1] = pivotX;     newY[1] = pivotY;
                newX[2] = pivotX + 1; newY[2] = pivotY + 1;
                newX[3] = pivotX;     newY[3] = pivotY + 1;
                break;
            case 1:
                newX[0] = pivotX + 1; newY[0] = pivotY;
                newX[1] = pivotX;     newY[1] = pivotY;
                newX[2] = pivotX - 1; newY[2] = pivotY;
                newX[3] = pivotX - 1; newY[3] = pivotY + 1;
                break;
            case 2:
                newX[0] = pivotX;     newY[0] = pivotY - 1;
                newX[1] = pivotX;     newY[1] = pivotY;
                newX[2] = pivotX;     newY[2] = pivotY + 1;
                newX[3] = pivotX - 1; newY[3] = pivotY - 1;
                break;
            default:
                newX[0] = pivotX + 1; newY[0] = pivotY - 1;
                newX[1] = pivotX + 1; newY[1] = pivotY;
                newX[2] = pivotX;     newY[2] = pivotY;
                newX[3] = pivotX - 1; newY[3] = pivotY;
                break;
        }

        if (!canOccupy(newX, newY)) {
            return;
        }

        // the new squares can overlap the old ones, so wipe the old cells
        // first, then draw the new ones
        for (int i = 0; i < 4; i++) {
            Game.board[yArr[i]][xArr[i]] = Game.def;
        }
        for (int i = 0; i < 4; i++) {
            xArr[i] = newX[i];
            yArr[i] = newY[i];
            Game.board[yArr[i]][xArr[i]] = type;
        }

        state = newState;
    }

}
