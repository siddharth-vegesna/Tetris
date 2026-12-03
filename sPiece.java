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
         * 0
         * 2 1
         *   3
         */

        type = 'S';

        // cell 2 is the middle one. S only has 2 ways to face (flat and upright)
        offX = new int[][] { { 1, 0, 0, -1 }, { 0, 1, 0, 1 } };
        offY = new int[][] { { -1, -1, 0, 0 }, { -1, 0, 0, 1 } };

    }

    /*
     * public void rotate(){
     * swapTiles(x4,y4, x3,y3);
     * swapTiles(x2,y2, x1,y1);
     * swapTiles(x2,y2, x2,y2+1);
     * }
     */
}
