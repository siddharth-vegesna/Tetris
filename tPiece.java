

public class tPiece extends Piece
{

     public tPiece()
     {
         xArr[2] = 3; yArr[2] = 0; xArr[1] = 4; yArr[1] = 0; xArr[0] = 5;
yArr[0] = 0;
                                   xArr[3] = 4; yArr[3] = 1;

         type = 'T';

     }

     @Override
     public boolean canMoveDown(){

         if(yArr[3] != 23){
             if(Game.board[yArr[3] + 1][xArr[3]] == Game.def &&
Game.board[yArr[2] + 1][xArr[2]] == Game.def && Game.board[yArr[0] +
1][xArr[0]] == Game.def){
                 return true;
             }
         }
         return false;
     }

     public boolean canMoveRight(){

         if(xArr[0] != 9){
             if(Game.board[yArr[0]][xArr[0] + 1] == Game.def &&
Game.board[yArr[3]][xArr[3] + 1] == Game.def){
                 return true;
             }
         }
         return false;
     }

     public boolean canMoveLeft(){

         if(xArr[2] != 0){
             if(Game.board[yArr[2]][xArr[2] - 1] == Game.def &&
Game.board[yArr[3]][xArr[3] - 1] == Game.def){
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

