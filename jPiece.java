public class jPiece extends Piece
{

     public jPiece()
     {
                            xArr[1] = 5; yArr[1] = 0;
                            xArr[2] = 5; yArr[2] = 1;
         xArr[4] = 4; yArr[4] = 2;   xArr[3] = 5; yArr[3] = 2;

         type = 'J';

     }

     @Override
     public boolean canMoveDown(){

         if(yArr[4] != 23){
             if(Game.board[yArr[4] + 1][xArr[4]] == Game.def &&
Game.board[yArr[3] + 1][xArr[3]] == Game.def){
                 return true;
             }
         }
         return false;
     }

     public boolean canMoveRight(){

         if(xArr[3] != 9){
             if(Game.board[yArr[1]][xArr[1] + 1] == Game.def &&
Game.board[yArr[2]][xArr[2] + 1] == Game.def &&
Game.board[yArr[3]][xArr[3] + 1] == Game.def){
                 return true;
             }
         }
         return false;
     }

     public boolean canMoveLeft(){

         if(xArr[4] != 0){
             if(Game.board[yArr[1]][xArr[1] - 1] == Game.def &&
Game.board[yArr[2]][xArr[2] - 1] == Game.def &&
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


