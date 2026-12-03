public class Piece {

    int[] xArr, yArr;

    char type;

    Piece() {
        xArr = new int[4];
        yArr = new int[4];
    }

    public boolean canMoveDown() {
        return canMove(0, 1);
    }

    public boolean canMoveRight() {
        return canMove(1, 0);
    }

    public boolean canMoveLeft() {
        return canMove(-1, 0);
    }

    public void rotate() {
    }

    public void revRotate() {
    }

    private boolean canMove(int dx, int dy) {

        int[] newX = new int[4];
        int[] newY = new int[4];

        for (int i = 0; i < 4; i++) {
            newX[i] = xArr[i] + dx;
            newY[i] = yArr[i] + dy;
        }

        return canOccupy(newX, newY);
    }

    protected boolean canOccupy(int[] newX, int[] newY) {

        for (int i = 0; i < 4; i++) {

            if (newX[i] < 0 || newX[i] >= Game.board[0].length ||
                    newY[i] < 0 || newY[i] >= Game.board.length) {
                return false;
            }

            if (Game.board[newY[i]][newX[i]] != Game.def && !isOwnCell(newX[i], newY[i])) {
                return false;
            }
        }
        return true;
    }

    private boolean isOwnCell(int x, int y) {

        for (int i = 0; i < 4; i++) {
            if (xArr[i] == x && yArr[i] == y) {
                return true;
            }
        }
        return false;
    }

    public void movePieceDown() {

        for (int i = 3; i >= 0; i--) {
            swapTiles(xArr[i], yArr[i], xArr[i], yArr[i] + 1);
        }
        for (int i = 0; i < 4; i++) {
            yArr[i]++;
        }
    }

    public void movePieceLeft() {

        for (int i = 3; i >= 0; i--) {
            swapTiles(xArr[i], yArr[i], xArr[i] - 1, yArr[i]);
        }
        for (int i = 0; i < 4; i++) {
            xArr[i]--;
        }
    }

    public void movePieceRight() {

        for (int i = 0; i < 4; i++) {
            swapTiles(xArr[i], yArr[i], xArr[i] + 1, yArr[i]);
        }
        for (int i = 0; i < 4; i++) {
            xArr[i]++;
        }
    }

    // swaps two squares of the board, a piece cell and the empty square it moves
    // into
    public void swapTiles(int xA, int yA, int xB, int yB) {

        char temp = Game.board[yA][xA];
        Game.board[yA][xA] = Game.board[yB][xB];
        Game.board[yB][xB] = temp;

    }
    /*
     * define:-
     *
     * 0 piece as :-
     *
     * 1 0
     * 3 2
     *
     * S piece:-
     *
     *   1 0
     * 3 2
     *
     * Z piece:-
     *
     * 3 1
     *   2 0
     *
     * I piece :-
     *
     * 0
     * 1
     * 2
     * 3
     *
     * L piece :-
     *
     * 0
     * 1
     * 3 2
     *
     * J piece :-
     *
     *   0
     *   1
     * 3 2
     *
     * T piece :-
     *
     * 2 1 0
     *   3
     *
     */

}
