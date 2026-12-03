

public class tPiece extends Piece
{

     public tPiece()
     {
         xArr[2] = 3; yArr[2] = 0; xArr[1] = 4; yArr[1] = 0; xArr[0] = 5;
yArr[0] = 0;
                                   xArr[3] = 4; yArr[3] = 1;

         type = 'T';

         // cell 1 is the middle one, it stays put when the T turns
         offX = new int[][] { { 1, 0, -1, 0 }, { 0, 0, -1, 0 }, { 0, 1, 0, -1 }, { 0, 1, 0, 0 } };
         offY = new int[][] { { 0, 0, 0, 1 }, { -1, 0, 0, 1 }, { -1, 0, 0, 0 }, { -1, 0, 0, 1 } };

     }

}

