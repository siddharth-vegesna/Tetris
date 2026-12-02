public class sPiece extends Piece {

    public sPiece() {

        xArr[2] = 5;
        yArr[2] = 0;
        xArr[1] = 6;
        yArr[1] = 0;
        xArr[4] = 4;
        yArr[4] = 1;
        xArr[3] = 5;
        yArr[3] = 1;

        // alternate state :-

        /*
         * 1
         * 4 2
         * 3
         */

        type = 'S';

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
