public class Piece
{
     int x1, y1;
     int x2, y2;
     int x3, y3;
     int x4, y4;

     int[] xArr, yArr;

     char type;

     Piece(){
         xArr = new int[4];
         yArr = new int[4];
     }

     public boolean canMoveDown(){return true;}

     public boolean canMoveRight(){return true;}

     public boolean canMoveLeft(){return true;}

     public void movePieceDown(){

         char temp;
         int xPos, yPos;

         for(int i = 0;i < 4; i++){
             if(i == 0){
                 xPos = xArr[4];
                 yPos = yArr[4];
             }else if(i == 1){
                 xPos = xArr[3];
                 yPos = yArr[3];
             }else if(i == 2){
                 xPos = xArr[2];
                 yPos = yArr[2];
             }else{
                 xPos = xArr[1];
                 yPos = yArr[1];
             }
             temp = Game.board[yPos][xPos];
             Game.board[yPos][xPos] = Game.board[yPos + 1][xPos];
             Game.board[yPos + 1][xPos] = temp;
         }
         yArr[1]++; yArr[2]++; yArr[3]++; yArr[4]++;
     }

     public void movePieceLeft(){
         char temp;
         int xPos, yPos;

         for(int i = 0;i < 4; i++){
             if(i == 0){
                 xPos = xArr[3];
                 yPos = yArr[3];
             }else if(i == 1){
                 xPos = xArr[2];
                 yPos = yArr[2];
             }else if(i == 2){
                 xPos = xArr[1];
                 yPos = yArr[1];
             }else{
                 xPos = xArr[0];
                 yPos = yArr[0];
             }
             temp = Game.board[yPos][xPos];
             Game.board[yPos][xPos] = Game.board[yPos][xPos - 1];
             Game.board[yPos][xPos - 1] = temp;
         }
         xArr[4]--; xArr[3]--; xArr[2]--; xArr[1]--;
     }

     public void movePieceRight(){
         char temp;
         int xPos, yPos;

         for(int i = 0;i < 4; i++){
             if(i == 0){
                 xPos = xArr[0];
                 yPos = yArr[0];
             }else if(i == 1){
                 xPos = xArr[1];
                 yPos = yArr[1];
             }else if(i == 2){
                 xPos = xArr[2];
                 yPos = yArr[2];
             }else{
                 xPos = xArr[3];
                 yPos = yArr[3];
             }
             temp = Game.board[yPos][xPos];
             Game.board[yPos][xPos] = Game.board[yPos][xPos + 1];
             Game.board[yPos][xPos + 1] = temp;
         }

         xArr[1]++; xArr[2]++; xArr[3]++; xArr[4]++;
     }

     public void swapTiles(int t1, int t2){

         int[] xArr = {x1, x2, x3, x4};
         int[] yArr = {y1, y2, y3, y4};

         int x1 = xArr[t1], x2 = xArr[t2];
         int y1 = xArr[t1], y2 = xArr[t2];


         /*

         switch(t1){
             case 1 :    x1 = this.x1;
                         y1 = this.y1;
                         break;

             case 2 :    x1 = this.x2;
                         y1 = this.y2;
                         break;

             case 3 :    x1 = this.x3;
                         y1 = this.y3;
                         break;

             case 4 :    x1 = this.x4;
                         y1 = this.y4;
                         break;

             default:    x1 = this.x1;
                         y1 = this.y1;
                         break;
         }

         switch(t2){
             case 1 :    x2 = this.x1;
                         y2 = this.y1;
                         break;

             case 2 :    x2 = this.x2;
                         y2 = this.y2;
                         break;

             case 3 :    x2 = this.x3;
                         y2 = this.y3;
                         break;

             case 4 :    x2 = this.x4;
                         y2 = this.y4;
                         break;

             default:    x2 = this.x1;
                         y2 = this.y1;
                         break;
         }
         */

         char temp = Game.board[y1][x1];
         Game.board[y1][x1] = Game.board[y2][x2];
         Game.board[y2][x2] = temp;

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
