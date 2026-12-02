
public class iPiece extends Piece
{

     public iPiece()
     {
         xArr[1] = 4; yArr[1] = 0;
         xArr[2] = 4; yArr[2] = 1;
         xArr[3] = 4; yArr[3] = 2;
         xArr[4] = 4; yArr[4] = 3;

         type = 'I';

     }

     @Override
     public boolean canMoveDown(){

         if(yArr[4] != 23){
             if(Game.board[yArr[4] + 1][xArr[4]] == Game.def){
                 return true;
             }
         }
         return false;
     }

     public boolean canMoveRight(){

         if(xArr[4] != 9){
             if(Game.board[yArr[4]][xArr[4] + 1] == Game.def){
                 return true;
             }
         }
         return false;
     }

     public boolean canMoveLeft(){
         if(xArr[4] != 0){
             if(Game.board[yArr[4]][xArr[4] - 1] == Game.def){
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


