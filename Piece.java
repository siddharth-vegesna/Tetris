public class Piece
{
     /*
      * The 4 cells of a piece are numbered 1 to 4 (index 0 is never used),
      * exactly like the diagrams at the bottom of this file.
      *
      * The numbering is what makes moving safe, because a cell must never
      * move onto a cell of the same piece that has not moved yet:
      *
      *   down  : 4, 3, 2, 1   (cell 4 is always at the bottom of any stack)
      *   left  : 4, 3, 2, 1   (a higher number is never to the right of a lower one)
      *   right : 1, 2, 3, 4
      */
     int[] xArr, yArr;

     char type;

     Piece(){
         xArr = new int[5];
         yArr = new int[5];
     }

     public boolean canMoveDown(){return canMove(0, 1);}

     public boolean canMoveRight(){return canMove(1, 0);}

     public boolean canMoveLeft(){return canMove(-1, 0);}

     // every piece that has no rotation yet just ignores the key
     public void rotate(){}

     public void revRotate(){}

     private boolean canMove(int dx, int dy){

         int[] newX = new int[5];
         int[] newY = new int[5];

         for(int i = 1; i <= 4; i++){
             newX[i] = xArr[i] + dx;
             newY[i] = yArr[i] + dy;
         }

         return canOccupy(newX, newY);
     }

     // true if every new position is on the board and is either empty
     // or one of the cells this piece is already standing on
     protected boolean canOccupy(int[] newX, int[] newY){

         for(int i = 1; i <= 4; i++){

             if(newX[i] < 0 || newX[i] >= Game.board[0].length ||
                newY[i] < 0 || newY[i] >= Game.board.length){
                 return false;
             }

             if(Game.board[newY[i]][newX[i]] != Game.def && !isOwnCell(newX[i], newY[i])){
                 return false;
             }
         }
         return true;
     }

     private boolean isOwnCell(int x, int y){

         for(int i = 1; i <= 4; i++){
             if(xArr[i] == x && yArr[i] == y){
                 return true;
             }
         }
         return false;
     }

     public void movePieceDown(){

         for(int i = 4; i >= 1; i--){
             swapTiles(xArr[i], yArr[i], xArr[i], yArr[i] + 1);
         }
         for(int i = 1; i <= 4; i++){
             yArr[i]++;
         }
     }

     public void movePieceLeft(){

         for(int i = 4; i >= 1; i--){
             swapTiles(xArr[i], yArr[i], xArr[i] - 1, yArr[i]);
         }
         for(int i = 1; i <= 4; i++){
             xArr[i]--;
         }
     }

     public void movePieceRight(){

         for(int i = 1; i <= 4; i++){
             swapTiles(xArr[i], yArr[i], xArr[i] + 1, yArr[i]);
         }
         for(int i = 1; i <= 4; i++){
             xArr[i]++;
         }
     }

     // swaps two squares of the board, a piece cell and the empty square it moves into
     public void swapTiles(int xA, int yA, int xB, int yB){

         char temp = Game.board[yA][xA];
         Game.board[yA][xA] = Game.board[yB][xB];
         Game.board[yB][xB] = temp;

     }
     /*
      * define:-
      *
      * 0 piece as :-
      *
      * 2 1
      * 4 3
      *
      * S piece:-
      *
      *   2 1
      * 4 3
      *
      * Z piece:-
      *
      * 4 2
      *   3 1
      *
      * I piece :-
      *
      * 1
      * 2
      * 3
      * 4
      *
      * L piece :-
      *
      * 1
      * 2
      * 4 3
      *
      * J piece :-
      *
      *   1
      *   2
      * 4 3
      *
      * T piece :-
      *
      * 3 2 1
      *   4
      *
      */

}
