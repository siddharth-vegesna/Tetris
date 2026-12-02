public class sPiece extends Piece {

    public sPiece() {

        xArr[1] = 5;
        yArr[1] = 0;
        xArr[0] = 6;
        yArr[0] = 0;
        xArr[3] = 4;
        yArr[3] = 1;
        xArr[2] = 5;
        yArr[2] = 1;

        // alternate state :-

        /*
         * 1
         * 4 2
         * 3
         */

        type = 'S';

    }

    @Override
    public boolean canMoveDown() {

        if (yArr[4] != 23) {
            if (Game.board[yArr[4] + 1][xArr[4]] == Game.def &&
                    Game.board[yArr[3] + 1][xArr[3]] == Game.def && Game.board[yArr[1] +
                            1][xArr[1]] == Game.def) {
                System.out.print("Reached!");
                return true;
            }
        }
        return false;
    }

    public boolean canMoveRight() {

        if (xArr[1] != 9) {
            if (Game.board[yArr[1]][xArr[1] + 1] == Game.def &&
                    Game.board[yArr[3]][xArr[3] + 1] == Game.def) {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveLeft() {

        if (xArr[4] != 0) {
            if (Game.board[yArr[4]][xArr[4] - 1] == Game.def &&
                    Game.board[yArr[2]][xArr[2] - 1] == Game.def) {
                return true;
            }
        }
        return false;
    }

    /*
     * public void rotate(){
     * swapTiles(x4,y4, x3,y3);
     * swapTiles(x2,y2, x1,y1);
     * swapTiles(x2,y2, x2,y2+1);
     * }
     */
    public void revRotate() {

    }
}
