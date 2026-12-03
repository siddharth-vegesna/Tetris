public class jPiece extends Piece
{

     public jPiece()
     {
                            xArr[0] = 5; yArr[0] = 0;
                            xArr[1] = 5; yArr[1] = 1;
         xArr[3] = 4; yArr[3] = 2;   xArr[2] = 5; yArr[2] = 2;

         type = 'J';

         // cell 1 is the middle one, it stays put when the J turns
         offX = new int[][] { { 0, 0, 0, -1 }, { -1, 1, 0, -1 }, { 1, 0, 0, 0 }, { 1, 0, -1, 1 } };
         offY = new int[][] { { -1, 0, 1, 1 }, { -1, 0, 0, 0 }, { -1, -1, 0, 1 }, { 0, 0, 0, 1 } };

     }

}
