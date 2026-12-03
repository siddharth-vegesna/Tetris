import java.util.Random;
import java.awt.event.*;
import javax.swing.*;

public class Game
{


     static char[][] board;

     static final char def = ' ';

     static int speed = 200;

     static Piece falling;

     Game(){
         initBoard();
     }

     public void printBoard(){

         StringBuilder frame = new StringBuilder("\033[H\033[2J\033[3J");

         for(int j = 0; j < board[0].length * 2 + 3; j++){
             frame.append("-");
         }
         frame.append("\n");

         for(int i = 0; i < board.length; i++){

             frame.append("| ");

             for(char elem : board[i]){
                 frame.append(elem + " ");
             }

             frame.append("|\n");
         }

         for(int j = 0; j < board[0].length * 2 + 3; j++){
             frame.append("-");
         }
         frame.append("\n");

         System.out.print(frame);
         System.out.flush();

     }

     public void initBoard(){

         board = new char[24][10];

         for(int i = 0; i  < board.length; i++){
             for(int j = 0; j  < board[i].length; j++){
                 board[i][j] = def;
             }
         }

     }

     public boolean moveDown(int yPos, int xPos){
         if(yPos != 23){

             char temp = board[yPos][xPos];
             board[yPos][xPos] = board[yPos + 1][xPos];
             board[yPos + 1][xPos] = temp;

             return true;
         }
         return false;
     }

     public void fallingPiece(){

         Random rand = new Random();

         char[] piecesArr = {'o','i','s','z','j','l','t'};
         char piece = piecesArr[rand.nextInt(piecesArr.length)];

        switch(piece){

             case 'o' :  falling = new oPiece();
                         break;

             case 'i' :  falling = new iPiece();
                         break;

             case 's' :  falling = new sPiece();
                         break;

             case 'z' :  falling = new zPiece();
                         break;

             case 'l' :  falling = new lPiece();
                         break;

             case 'j' :  falling = new jPiece();
                         break;

             case 't' :  falling = new tPiece();
                         break;

             default  :  falling = new tPiece();
                         break;
         }

         for(int i = 1; i <= 4; i++){
             board[falling.yArr[i]][falling.xArr[i]] = falling.type;
         }

         try{
             while(falling.canMoveDown()){
                 falling.movePieceDown();
                 printBoard();
                 Thread.sleep(speed);
             }
         } catch (InterruptedException e){

         }

         //here just put smth like if y1 is 0 then game over u lose;
     }

     public static void level(int num){
         if(num < 10){
             speed = 300;
         } else if(num < 20){
             speed = 250;
         } else if(num < 30){
             speed = 200;
         } else if(num < 40){
             speed = 150;
         } else if(num < 50){
             speed = 100;
         }else{
             speed = 75;
         }
     }

     public static void main(String[] args){
         Game obj = new Game();


         JFrame keys = new JFrame();
         keys.addKeyListener(

             new KeyAdapter(){

                 public void keyPressed(KeyEvent e){

                     int keyCode = e.getKeyCode();

                     if (keyCode == KeyEvent.VK_LEFT) {
                         if(falling.canMoveLeft()){
                             falling.movePieceLeft();
                         }
                     }
                     else if (keyCode == KeyEvent.VK_RIGHT) {
                         if(falling.canMoveRight()){
                             falling.movePieceRight();
                         }
                     }
                     else if (keyCode == KeyEvent.VK_DOWN) {
                         if(falling.canMoveDown()){
                             falling.movePieceDown();
                         }
                     }
                     else if (keyCode == KeyEvent.VK_UP) {
                         falling.rotate();
                     }

                 }
             }
         );

         keys.setVisible(true);
         keys.setTitle("KeyLogger");
         keys.setSize(200,65);
         JPanel p = new JPanel();
         JLabel l = new JLabel("Select me to type arrows");
         p.add(l);keys.add(p);



         for(int i = 0; true; i++){
             level(i);
             obj.fallingPiece();
         }
     }
}
/*
         try{

             switch(piece){

                 case 'o' :  x1 = 4; y1 = 0;
                             x2 = 5; y2 = 0;
                             x3 = 4; y3 = 1;
                             x4 = 5; y4 = 1;
                             board[y1][x1] = '0';
                             board[y2][x2] = '0';
                             board[y3][x3] = '0';
                             board[y4][x4] = '0';
                             break;

                 case 'i' :  x1 = 4; y1 = 0;
                             x2 = 4; y2 = 1;
                             x3 = 4; y3 = 2;
                             x4 = 4; y4 = 3;
                             board[y1][x1] = 'I';
                             board[y2][x2] = 'I';
                             board[y3][x3] = 'I';
                             board[y4][x4] = 'I';
                             break;

                 case 's' :  x1 = 5; y1 = 0;
                             x2 = 4; y2 = 0;
                             x3 = 4; y3 = 1;
                             x4 = 3; y4 = 1;
                             board[y1][x1] = 'S';
                             board[y2][x2] = 'S';
                             board[y3][x3] = 'S';
                             board[y4][x4] = 'S';
                             break;

                 case 'z' :  x1 = 4; y1 = 0;
                             x2 = 5; y2 = 0;
                             x3 = 5; y3 = 1;
                             x4 = 6; y4 = 1;
                             board[y1][x1] = 'Z';
                             board[y2][x2] = 'Z';
                             board[y3][x3] = 'Z';
                             board[y4][x4] = 'Z';
                             break;

                 case 'j' :  x1 = 5; y1 = 0;
                             x2 = 5; y2 = 1;
                             x3 = 5; y3 = 2;
                             x4 = 4; y4 = 2;
                             board[y1][x1] = 'j';
                             board[y2][x2] = 'j';
                             board[y3][x3] = 'j';
                             board[y4][x4] = 'j';
                             break;

                 case 'l' :  x1 = 4; y1 = 0;
                             x2 = 4; y2 = 1;
                             x3 = 4; y3 = 2;
                             x4 = 5; y4 = 2;
                             board[y1][x1] = 'L';
                             board[y2][x2] = 'L';
                             board[y3][x3] = 'L';
                             board[y4][x4] = 'L';
                             break;

                 case 't' :  x1 = 5; y1 = 0;
                             x2 = 4; y2 = 0;
                             x3 = 3; y3 = 0;
                             x4 = 4; y4 = 1;
                             board[y1][x1] = 'T';
                             board[y2][x2] = 'T';
                             board[y3][x3] = 'T';
                             board[y4][x4] = 'T';
                             break;

                 default  :  x1 = 5; y1 = 0;
                             x2 = 4; y2 = 0;
                             x3 = 3; y3 = 0;
                             x4 = 4; y4 = 1;
                             //T-piece
                             board[y1][x1] = 'T';
                             board[y2][x2] = 'T';
                             board[y3][x3] = 'T';
                             board[y4][x4] = 'T';
                             break;
             }

             loop : while(true){

                 switch(piece){

                     case 'o' :  if(!canMoveDown(y3,x3) ||
!canMoveDown(y4, x4)){
                                     break loop;
                                 }break;

                     case 'i' :  if(!canMoveDown(y4, x4)){
                                     break loop;
                                 }break;

                     case 's' :  if(!canMoveDown(y1,x1)
||!canMoveDown(y3,x3) || !canMoveDown(y4, x4)){
                                     break loop;
                                 }break;

                     case 'z' :  if(!canMoveDown(y1,x1)
||!canMoveDown(y3,x3) || !canMoveDown(y4, x4)){
                                     break loop;
                                 }break;

                     case 'j' :  if(!canMoveDown(y3,x3) ||
!canMoveDown(y4, x4)){
                                     break loop;
                                 }break;

                     case 'l' :  if(!canMoveDown(y3,x3) ||
!canMoveDown(y4, x4)){
                                     break loop;
                                 }break;

                     case 't' :  if(!canMoveDown(y1,x1) ||
!canMoveDown(y3,x3) || !canMoveDown(y4, x4)){
                                     break loop;
                                 }break;

                 }

                 moveDown(y4, x4);
                 moveDown(y3, x3);
                 moveDown(y2, x2);
                 moveDown(y1, x1);
                 printBoard();
                 speed = 200;
                 Thread.sleep(speed);
                 y1++; y2++; y3++; y4++;

             }

         }catch(Exception E){

         }
         */

//TODO: Clear row when complete.

//TODO: Points.

//TODO: Game over.

//GUI Pass 2.