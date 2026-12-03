public class zPiece extends Piece
{

     public zPiece()
     {

         xArr[3] = 4; yArr[3] = 0;    xArr[1] = 5; yArr[1] = 0;
                            xArr[2] = 5; yArr[2] = 1;    xArr[0] = 6;
yArr[0] = 1;

         type = 'Z';

         // cell 2 is the middle one. Z only has 2 ways to face (flat and upright)
         offX = new int[][] { { 1, 0, 0, -1 }, { 1, 1, 0, 0 } };
         offY = new int[][] { { 0, -1, 0, -1 }, { -1, 0, 0, 1 } };

     }

}
