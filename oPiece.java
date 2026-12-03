
public class oPiece extends Piece
{

     public oPiece()
     {

         xArr[1] = 4; yArr[1] = 0;    xArr[0] = 5; yArr[0] = 0;
         xArr[3] = 4; yArr[3] = 1;    xArr[2] = 5; yArr[2] = 1;

         type = '0';

     }

     // a square looks the same however you turn it, so turning does nothing
     public void rotate(){

     }

     public void revRotate(){

     }

}
