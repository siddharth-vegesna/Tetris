
public class iPiece extends Piece
{
     // false = standing up (1 on top, 4 at the bottom)
     // true  = lying down  (4 on the left, 1 on the right)
     private boolean horizontal = false;

     public iPiece()
     {
         xArr[1] = 4; yArr[1] = 0;
         xArr[2] = 4; yArr[2] = 1;
         xArr[3] = 4; yArr[3] = 2;
         xArr[4] = 4; yArr[4] = 3;

         type = 'I';

     }

     /*
      * The piece keeps the column of cell 3 and the row of cell 4, so
      * it never sinks into the floor and never drifts when you rotate twice.
      * The numbering is kept the same way round in both positions
      * (4 left of 3 left of 2 left of 1) so the move order in Piece still works.
      *
      *   standing          lying down
      *      1
      *      2
      *      3
      *      4        ->    4 3 2 1
      */
     @Override
     public void rotate(){

         int column = xArr[3];
         int row = yArr[4];

         int[] newX = new int[5];
         int[] newY = new int[5];

         for(int i = 1; i <= 4; i++){
             if(horizontal){
                 newX[i] = column;
                 newY[i] = row + (i - 4);
             } else {
                 newX[i] = column + (3 - i);
                 newY[i] = row;
             }
         }

         if(!canOccupy(newX, newY)){
             return;
         }

         // the new squares can overlap the old ones, so swapping one cell at a
         // time is not safe here: wipe the old cells first, then draw the new ones
         for(int i = 1; i <= 4; i++){
             Game.board[yArr[i]][xArr[i]] = Game.def;
         }
         for(int i = 1; i <= 4; i++){
             xArr[i] = newX[i];
             yArr[i] = newY[i];
             Game.board[yArr[i]][xArr[i]] = type;
         }

         horizontal = !horizontal;
     }

     // an I piece only has two positions, so turning back is the same as turning
     @Override
     public void revRotate(){
         rotate();
     }

}
