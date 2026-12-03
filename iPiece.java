
public class iPiece extends Piece
{
     // false = standing up (0 on top, 3 at the bottom)
     // true  = lying down  (3 on the left, 0 on the right)
     private boolean horizontal = false;

     public iPiece()
     {
         xArr[0] = 4; yArr[0] = 0;
         xArr[1] = 4; yArr[1] = 1;
         xArr[2] = 4; yArr[2] = 2;
         xArr[3] = 4; yArr[3] = 3;

         type = 'I';

     }

     /*
      * The piece keeps the column of cell 2 and the row of cell 3, so
      * it never sinks into the floor and never drifts when you rotate twice.
      * The numbering is kept the same way round in both positions
      * (3 left of 2 left of 1 left of 0) so the move order in Piece still works.
      *
      *   standing          lying down
      *      0
      *      1
      *      2
      *      3        ->    3 2 1 0
      */
     @Override
     public void rotate(){

         int column = xArr[2];
         int row = yArr[3];

         int[] newX = new int[4];
         int[] newY = new int[4];

         for(int i = 0; i < 4; i++){
             if(horizontal){
                 newX[i] = column;
                 newY[i] = row + (i - 3);
             } else {
                 newX[i] = column + (2 - i);
                 newY[i] = row;
             }
         }

         if(!canOccupy(newX, newY)){
             return;
         }

         // the new squares can overlap the old ones, so swapping one cell at a
         // time is not safe here: wipe the old cells first, then draw the new ones
         for(int i = 0; i < 4; i++){
             Game.board[yArr[i]][xArr[i]] = Game.def;
         }
         for(int i = 0; i < 4; i++){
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
