import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import javax.imageio.ImageIO;
import javax.swing.*;

// the screen you play on: the board, the next 3 pieces, score, level and lines
public class GamePanel extends JPanel {

    static final Color BLUE = new Color(26, 54, 130);

    // the folder with the tile pictures
    static final String TILES = "tetris_tiles/64px/";

    Screens screens;

    // redraws the screen about 60 times a second
    Timer timer;

    // size of one square on the screen in pixels, and of the small ones in the "next" boxes
    int cell = 28;
    int small;

    // the pictures, one for each letter on the board (' ' is the empty square)
    HashMap<Character, BufferedImage> big = new HashMap<Character, BufferedImage>();
    HashMap<Character, BufferedImage> little = new HashMap<Character, BufferedImage>();
    BufferedImage frame;

    // true once the game is over
    boolean finished = false;

    public GamePanel(Screens screens) {

        this.screens = screens;

        // make the squares fit the height of the screen (the board is 26 squares tall with the frame)
        try {
            int h = Toolkit.getDefaultToolkit().getScreenSize().height;
            cell = Math.max(20, Math.min(32, (h - 150) / 26));
        } catch (HeadlessException e) {
            cell = 28;
        }
        small = cell * 2 / 3;

        setPreferredSize(new Dimension(cell * 20, cell * 26));
        setFocusable(true);

        loadPictures();

        // the keys: all the real work is in Game.handleKey
        addKeyListener(new KeyAdapter() {

            public void keyPressed(KeyEvent e) {
                Game.handleKey(e.getKeyCode(), true);
            }

            public void keyReleased(KeyEvent e) {
                Game.handleKey(e.getKeyCode(), false);
            }
        });

        timer = new Timer(16, new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                tick();
            }
        });
    }

    // reads the pictures from the folder and makes them the right size once
    void loadPictures() {

        String[] files = { "I", "O", "S", "Z", "J", "L", "T", "empty" };
        char[] letters = { 'I', '0', 'S', 'Z', 'J', 'L', 'T', Game.def };

        try {
            for (int i = 0; i < files.length; i++) {
                BufferedImage img = ImageIO.read(new File(TILES + files[i] + ".png"));
                big.put(letters[i], resize(img, cell, cell));
                little.put(letters[i], resize(img, small, small));
            }

            BufferedImage f = ImageIO.read(new File(TILES + "frame_10x24.png"));
            frame = resize(f, cell * 12, cell * 26);

        } catch (IOException e) {
            // no pictures: the game still works, it just draws plain squares
            System.out.println("could not load the tile pictures: " + e.getMessage());
        }
    }

    BufferedImage resize(BufferedImage img, int w, int h) {

        BufferedImage out = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = out.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g.drawImage(img, 0, 0, w, h, null);
        g.dispose();
        return out;
    }

    // starts the redrawing, called when a game starts
    public void begin() {
        finished = false;
        timer.start();

        // the keyboard has to be given to this panel (the button had it before), and
        // again a moment later in case the screen had not finished switching yet
        requestFocusInWindow();
        SwingUtilities.invokeLater(new Runnable() {

            public void run() {
                requestFocusInWindow();
            }
        });
    }

    // runs 60 times a second: redraw, and see if the game is over
    void tick() {

        repaint();

        boolean over;
        synchronized (Game.class) {
            over = Game.gameOver;
        }

        if (over && !finished) {
            finished = true;
            timer.stop();

            // leave the last picture on screen for a moment, then go to the game over screen
            Timer wait = new Timer(1500, new ActionListener() {

                public void actionPerformed(ActionEvent e) {
                    screens.showGameOver();
                }
            });
            wait.setRepeats(false);
            wait.start();
        }
    }

    // draws one square: the picture, or a plain square if the pictures did not load
    void drawTile(Graphics g, HashMap<Character, BufferedImage> pictures, char letter, int x, int y, int size) {

        BufferedImage img = pictures.get(letter);

        if (img != null) {
            g.drawImage(img, x, y, null);
        } else {
            g.setColor(letter == Game.def ? Color.BLACK : Color.LIGHT_GRAY);
            g.fillRect(x, y, size - 1, size - 1);
        }
    }

    protected void paintComponent(Graphics g0) {

        super.paintComponent(g0);

        Graphics2D g = (Graphics2D) g0;
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        g.setColor(BLUE);
        g.fillRect(0, 0, getWidth(), getHeight());

        // copy what we need while the game thread is not changing it
        char[][] b = new char[24][];
        int[][] nextX = new int[3][];
        int[][] nextY = new int[3][];
        char[] nextType = new char[3];
        int score, lines, level;
        boolean over;

        synchronized (Game.class) {

            if (Game.board == null) {
                return;
            }

            for (int y = 0; y < 24; y++) {
                b[y] = Game.board[y].clone();
            }

            for (int i = 0; i < 3; i++) {
                if (Game.next[i] != null) {
                    nextX[i] = Game.next[i].xArr.clone();
                    nextY[i] = Game.next[i].yArr.clone();
                    nextType[i] = Game.next[i].type;
                }
            }

            score = Game.score;
            lines = Game.lines;
            level = Game.currentLevel;
            over = Game.gameOver;
        }

        // the board (the frame is 1 square thick, so the board starts 1 square in)
        for (int y = 0; y < 24; y++) {
            for (int x = 0; x < 10; x++) {
                drawTile(g, big, b[y][x], cell + x * cell, cell + y * cell, cell);
            }
        }

        if (frame != null) {
            g.drawImage(frame, 0, 0, null);
        }

        // the side: next 3 pieces, then score, level and lines
        int sideX = cell * 12 + cell / 2;
        int sideW = cell * 7 + cell / 2;

        g.setColor(new Color(0, 0, 0, 90));
        g.fillRoundRect(sideX, cell, sideW, small * 14 + 20, 14, 14);

        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, cell * 2 / 3));
        g.drawString("NEXT", sideX + 12, cell + cell * 2 / 3 + 4);

        for (int i = 0; i < 3; i++) {

            if (nextX[i] == null) {
                continue;
            }

            // move the piece to the corner so it can be drawn in its own little box
            int minX = 99;
            int minY = 99;
            for (int k = 0; k < 4; k++) {
                minX = Math.min(minX, nextX[i][k]);
                minY = Math.min(minY, nextY[i][k]);
            }

            int boxY = cell + cell + i * small * 4 + i * 6;
            for (int k = 0; k < 4; k++) {
                drawTile(g, little, nextType[i], sideX + 16 + (nextX[i][k] - minX) * small, boxY + (nextY[i][k] - minY) * small, small);
            }
        }

        int textY = cell + small * 14 + 20 + cell;
        g.setFont(new Font("SansSerif", Font.BOLD, cell * 2 / 3));
        drawStat(g, "SCORE", "" + score, sideX, textY, sideW);
        drawStat(g, "LEVEL", "" + level, sideX, textY + cell * 2, sideW);
        drawStat(g, "LINES", "" + lines, sideX, textY + cell * 4, sideW);

        g.setFont(new Font("SansSerif", Font.PLAIN, cell / 2));
        g.setColor(new Color(220, 230, 255));
        String[] help = { "Left / Right : move", "Down : soft drop", "Up : rotate", "Z : rotate back", "Space : hard drop" };
        for (int i = 0; i < help.length; i++) {
            g.drawString(help[i], sideX + 4, cell * 25 - (help.length - 1 - i) * (cell * 2 / 3));
        }

        if (over) {
            g.setColor(new Color(0, 0, 0, 150));
            g.fillRect(cell, cell, cell * 10, cell * 24);
            g.setColor(Color.WHITE);
            g.setFont(new Font("SansSerif", Font.BOLD, cell));
            String text = "GAME OVER";
            g.drawString(text, cell + (cell * 10 - g.getFontMetrics().stringWidth(text)) / 2, cell * 13);
        }
    }

    // a small label with the number under it
    void drawStat(Graphics2D g, String label, String value, int x, int y, int w) {

        g.setColor(new Color(0, 0, 0, 90));
        g.fillRoundRect(x, y, w, cell * 3 / 2 + 8, 14, 14);

        g.setColor(new Color(220, 230, 255));
        g.setFont(new Font("SansSerif", Font.BOLD, cell / 2));
        g.drawString(label, x + 12, y + cell / 2 + 4);

        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, cell * 2 / 3));
        g.drawString(value, x + 12, y + cell * 3 / 2 + 2);
    }
}
