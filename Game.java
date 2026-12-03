import java.util.Random;
import java.util.HashSet;
import java.awt.event.*;
import javax.swing.*;

public class Game {

    static char[][] board;

    static final char def = ' ';

    static int speed = 200;

    static Piece falling;

    // the next 3 pieces, next[0] is the one that comes out first
    static Piece[] next = new Piece[3];

    static int score = 0;

    static int lines = 0;

    static int currentLevel = 1;

    // true while the down arrow is held
    static boolean softDrop = false;

    // set by the space bar, makes the piece lock right now
    static boolean lockNow = false;

    static boolean gameOver = false;

    // keys that are being held right now (so holding UP does not spin forever)
    static HashSet<Integer> held = new HashSet<Integer>();


    Game() {
        initBoard();

        score = 0;
        lines = 0;
        currentLevel = 1;
        softDrop = false;
        lockNow = false;
        gameOver = false;
        falling = null;
        next = new Piece[3];
        held.clear();
        level(currentLevel);
    }

    public void printBoard() {

        StringBuilder frame = new StringBuilder("\033[H\033[2J\033[3J");

        for (int j = 0; j < board[0].length * 2 + 3; j++) {
            frame.append("-");
        }
        frame.append("\n");

        for (int i = 0; i < board.length; i++) {

            frame.append("| ");

            for (char elem : board[i]) {
                frame.append(elem + " ");
            }

            frame.append("|\n");
        }

        for (int j = 0; j < board[0].length * 2 + 3; j++) {
            frame.append("-");
        }
        frame.append("\n");

        System.out.print(frame);
        System.out.flush();

    }

    public void initBoard() {

        board = new char[24][10];

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = def;
            }
        }

    }

    public boolean moveDown(int yPos, int xPos) {
        if (yPos != 23) {

            char temp = board[yPos][xPos];
            board[yPos][xPos] = board[yPos + 1][xPos];
            board[yPos + 1][xPos] = temp;

            return true;
        }
        return false;
    }

    // makes one random piece (this used to sit inside fallingPiece)
    public static Piece randomPiece() {

        Random rand = new Random();

        char[] piecesArr = { 'o', 'i', 's', 'z', 'j', 'l', 't' };
        char piece = piecesArr[rand.nextInt(piecesArr.length)];

        // piece = 'i';

        switch (piece) {

            case 'o':
                return new oPiece();

            case 'i':
                return new iPiece();

            case 's':
                return new sPiece();

            case 'z':
                return new zPiece();

            case 'l':
                return new lPiece();

            case 'j':
                return new jPiece();

            case 't':
                return new tPiece();

            default:
                return new tPiece();
        }
    }

    public void fallingPiece() {

        // the key thread and this thread both change the board, so they take
        // turns: only one of them can be inside synchronized (Game.class) at a time
        synchronized (Game.class) {

            // first time only: fill the whole queue
            if (next[0] == null) {
                next[0] = randomPiece();
                next[1] = randomPiece();
                next[2] = randomPiece();
            }

            // take the first one, move the others up, make a new last one
            falling = next[0];
            next[0] = next[1];
            next[1] = next[2];
            next[2] = randomPiece();

            lockNow = false;

            // no room for the new piece means the stack reached the top
            for (int i = 0; i < 4; i++) {
                if (board[falling.yArr[i]][falling.xArr[i]] != def) {
                    gameOver = true;
                    falling = null;
                    return;
                }
            }

            for (int i = 0; i < 4; i++) {
                board[falling.yArr[i]][falling.xArr[i]] = falling.type;
            }
        }

        try {

            // how many ms since the piece last moved down
            int waited = 0;
            long before = System.currentTimeMillis();

            while (true) {

                Thread.sleep(10);

                // use the real clock, a sleep(10) can take a bit longer than 10 ms
                long now = System.currentTimeMillis();
                waited += (int) (now - before);
                before = now;

                synchronized (Game.class) {

                    if (lockNow) {
                        break;
                    }

                    // holding down makes it fall every 40 ms (unless the level is faster)
                    int delay = speed;
                    if (softDrop && delay > 40) {
                        delay = 40;
                    }

                    if (falling.canMoveDown()) {
                        if (waited >= delay) {
                            falling.movePieceDown();
                            if (softDrop) {
                                score++;
                            }
                            waited = 0;
                            printBoard();
                        }
                    } else if (waited >= 400) {
                        // sitting on the floor or the stack: 0.4 s to slide it before it locks
                        break;
                    }
                }
            }
        } catch (InterruptedException e) {
        }

        synchronized (Game.class) {

            // the piece is done, keys must not move it any more
            falling = null;

            int cleared = clearLines();

            int[] points = { 0, 100, 300, 500, 800 };
            score += points[cleared] * currentLevel;

            lines += cleared;
            currentLevel = Math.min(15, lines / 10 + 1);
            level(currentLevel);
        }
    }

    // removes every full row, drops everything above it, returns how many it removed
    public int clearLines() {

        int cleared = 0;
        int y = board.length - 1;

        while (y >= 0) {

            boolean full = true;
            for (int x = 0; x < board[y].length; x++) {
                if (board[y][x] == def) {
                    full = false;
                }
            }

            if (full) {
                // copy every row above it down by one
                for (int r = y; r > 0; r--) {
                    for (int x = 0; x < board[r].length; x++) {
                        board[r][x] = board[r - 1][x];
                    }
                }
                // and the top row is empty now
                for (int x = 0; x < board[0].length; x++) {
                    board[0][x] = def;
                }
                cleared++;
                // do not move y, the row that dropped into this spot might be full too
            } else {
                y--;
            }
        }

        return cleared;
    }

    // speed from the level, using the official Tetris formula:
    // seconds per row = (0.8 - (level - 1) * 0.007) ^ (level - 1)
    // level 1 = 1 row a second, level 10 = about 16 rows a second
    public static void level(int num) {

        double seconds = Math.pow(0.8 - (num - 1) * 0.007, num - 1);
        speed = (int) (seconds * 1000);

        // faster than this is not playable
        if (speed < 20) {
            speed = 20;
        }
    }

    // called for every key press and every key release
    public static void handleKey(int keyCode, boolean pressed) {

        synchronized (Game.class) {

            // the OS repeats a held key, this is true for those repeats
            boolean repeat = false;
            if (pressed) {
                repeat = !held.add(keyCode);
            } else {
                held.remove(keyCode);
            }

            if (keyCode == KeyEvent.VK_DOWN) {
                softDrop = pressed;
            }

            // nothing to move between pieces or after game over
            if (falling == null || gameOver || !pressed) {
                return;
            }

            if (keyCode == KeyEvent.VK_LEFT) {
                if (falling.canMoveLeft()) {
                    falling.movePieceLeft();
                }
            } else if (keyCode == KeyEvent.VK_RIGHT) {
                if (falling.canMoveRight()) {
                    falling.movePieceRight();
                }
            } else if (keyCode == KeyEvent.VK_UP && !repeat) {
                falling.rotate();
            } else if (keyCode == KeyEvent.VK_Z && !repeat) {
                falling.revRotate();
            } else if (keyCode == KeyEvent.VK_SPACE && !repeat) {
                // hard drop: straight to the bottom, 2 points a row
                while (falling.canMoveDown()) {
                    falling.movePieceDown();
                    score += 2;
                }
                lockNow = true;
            }
        }
    }

    public static void main(String[] args) {
        Game obj = new Game();

        JFrame keys = new JFrame();
        keys.addKeyListener(

                new KeyAdapter() {

                    public void keyPressed(KeyEvent e) {
                        handleKey(e.getKeyCode(), true);
                    }

                    public void keyReleased(KeyEvent e) {
                        handleKey(e.getKeyCode(), false);
                    }
                });

        keys.setVisible(true);
        keys.setTitle("KeyLogger");
        keys.setSize(200, 65);

        JPanel p = new JPanel();
        JLabel l = new JLabel("Select me to type arrows");
        p.add(l);
        keys.add(p);


        while (!gameOver) {
            obj.fallingPiece();
        }

        System.out.println("GAME OVER, score " + score);

    }
}
/*
 * try{
 * 
 * switch(piece){
 * 
 * case 'o' : x1 = 4; y1 = 0;
 * x2 = 5; y2 = 0;
 * x3 = 4; y3 = 1;
 * x4 = 5; y4 = 1;
 * board[y1][x1] = '0';
 * board[y2][x2] = '0';
 * board[y3][x3] = '0';
 * board[y4][x4] = '0';
 * break;
 * 
 * case 'i' : x1 = 4; y1 = 0;
 * x2 = 4; y2 = 1;
 * x3 = 4; y3 = 2;
 * x4 = 4; y4 = 3;
 * board[y1][x1] = 'I';
 * board[y2][x2] = 'I';
 * board[y3][x3] = 'I';
 * board[y4][x4] = 'I';
 * break;
 * 
 * case 's' : x1 = 5; y1 = 0;
 * x2 = 4; y2 = 0;
 * x3 = 4; y3 = 1;
 * x4 = 3; y4 = 1;
 * board[y1][x1] = 'S';
 * board[y2][x2] = 'S';
 * board[y3][x3] = 'S';
 * board[y4][x4] = 'S';
 * break;
 * 
 * case 'z' : x1 = 4; y1 = 0;
 * x2 = 5; y2 = 0;
 * x3 = 5; y3 = 1;
 * x4 = 6; y4 = 1;
 * board[y1][x1] = 'Z';
 * board[y2][x2] = 'Z';
 * board[y3][x3] = 'Z';
 * board[y4][x4] = 'Z';
 * break;
 * 
 * case 'j' : x1 = 5; y1 = 0;
 * x2 = 5; y2 = 1;
 * x3 = 5; y3 = 2;
 * x4 = 4; y4 = 2;
 * board[y1][x1] = 'j';
 * board[y2][x2] = 'j';
 * board[y3][x3] = 'j';
 * board[y4][x4] = 'j';
 * break;
 * 
 * case 'l' : x1 = 4; y1 = 0;
 * x2 = 4; y2 = 1;
 * x3 = 4; y3 = 2;
 * x4 = 5; y4 = 2;
 * board[y1][x1] = 'L';
 * board[y2][x2] = 'L';
 * board[y3][x3] = 'L';
 * board[y4][x4] = 'L';
 * break;
 * 
 * case 't' : x1 = 5; y1 = 0;
 * x2 = 4; y2 = 0;
 * x3 = 3; y3 = 0;
 * x4 = 4; y4 = 1;
 * board[y1][x1] = 'T';
 * board[y2][x2] = 'T';
 * board[y3][x3] = 'T';
 * board[y4][x4] = 'T';
 * break;
 * 
 * default : x1 = 5; y1 = 0;
 * x2 = 4; y2 = 0;
 * x3 = 3; y3 = 0;
 * x4 = 4; y4 = 1;
 * //T-piece
 * board[y1][x1] = 'T';
 * board[y2][x2] = 'T';
 * board[y3][x3] = 'T';
 * board[y4][x4] = 'T';
 * break;
 * }
 * 
 * loop : while(true){
 * 
 * switch(piece){
 * 
 * case 'o' : if(!canMoveDown(y3,x3) ||
 * !canMoveDown(y4, x4)){
 * break loop;
 * }break;
 * 
 * case 'i' : if(!canMoveDown(y4, x4)){
 * break loop;
 * }break;
 * 
 * case 's' : if(!canMoveDown(y1,x1)
 * ||!canMoveDown(y3,x3) || !canMoveDown(y4, x4)){
 * break loop;
 * }break;
 * 
 * case 'z' : if(!canMoveDown(y1,x1)
 * ||!canMoveDown(y3,x3) || !canMoveDown(y4, x4)){
 * break loop;
 * }break;
 * 
 * case 'j' : if(!canMoveDown(y3,x3) ||
 * !canMoveDown(y4, x4)){
 * break loop;
 * }break;
 * 
 * case 'l' : if(!canMoveDown(y3,x3) ||
 * !canMoveDown(y4, x4)){
 * break loop;
 * }break;
 * 
 * case 't' : if(!canMoveDown(y1,x1) ||
 * !canMoveDown(y3,x3) || !canMoveDown(y4, x4)){
 * break loop;
 * }break;
 * 
 * }
 * 
 * moveDown(y4, x4);
 * moveDown(y3, x3);
 * moveDown(y2, x2);
 * moveDown(y1, x1);
 * printBoard();
 * speed = 200;
 * Thread.sleep(speed);
 * y1++; y2++; y3++; y4++;
 * 
 * }
 * 
 * }catch(Exception E){
 * 
 * }
 */

// DONE: Clear row when complete.

// DONE: Points.

// DONE: Game over.

// GUI Pass 2.