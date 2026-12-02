public class zPiece extends Piece
{

     public zPiece()
     {

         xArr[4] = 4; yArr[4] = 0;    xArr[2] = 5; yArr[2] = 0;
                            xArr[3] = 5; yArr[3] = 1;    xArr[1] = 6;
yArr[1] = 1;

         type = 'Z';

     }


     public boolean canMoveDown(){

         if(yArr[4] != 23){
             if(Game.board[yArr[4] + 1][xArr[4]] == Game.def &&
Game.board[yArr[3] + 1][xArr[3]] == Game.def && Game.board[yArr[1] +
1][xArr[1]] == Game.def){
                 return true;
             }
         }
         return false;
     }

     public boolean canMoveRight(){

         if(xArr[1] != 9){
             if(Game.board[yArr[1]][xArr[1] + 1] == Game.def &&
Game.board[yArr[2]][xArr[2] + 1] == Game.def){
                 return true;
             }
         }
         return false;
     }

     public boolean canMoveLeft(){

         if(xArr[4] != 0){
             if(Game.board[yArr[3]][xArr[3] - 1] == Game.def &&
Game.board[yArr[4]][xArr[4] - 1] == Game.def){
                 return true;
             }
         }
         return false;
     }

     public void rotate(){

     }

     public void revRotate(){

     }

}
