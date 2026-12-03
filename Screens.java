import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

// holds the 3 screens (menu, game, game over) and shows one at a time
public class Screens extends JPanel {

    static final Color BLUE = new Color(26, 54, 130);

    // the layout that keeps a few panels on top of each other and shows one
    CardLayout cards = new CardLayout();

    JPanel menu = new JPanel();
    GamePanel gamePanel = new GamePanel(this);
    JPanel over = new JPanel();

    // the 5 high score lines, one set on the menu and one on the game over screen
    JLabel[] menuRows = new JLabel[HighScores.MAX];
    JLabel[] overRows = new JLabel[HighScores.MAX];

    // game over screen
    JLabel finalScore = new JLabel();
    JPanel nameRow = new JPanel();
    JTextField nameField = new JTextField(10);
    JButton saveButton = new JButton("Save score");

    // the score of the game that just ended
    int lastScore = 0;

    public Screens() {

        setLayout(cards);

        makeMenu();
        makeOver();

        add(menu, "menu");
        add(gamePanel, "game");
        add(over, "over");

        showMenu();
    }

    // a label in the right colour and size
    JLabel label(String text, int size, int style) {

        JLabel l = new JLabel(text);
        l.setForeground(Color.WHITE);
        l.setFont(new Font("SansSerif", style, size));
        l.setAlignmentX(Component.CENTER_ALIGNMENT);
        return l;
    }

    // a line of the high score list
    JLabel scoreLabel() {

        JLabel l = label(" ", 18, Font.BOLD);
        l.setFont(new Font("Monospaced", Font.BOLD, 18));
        return l;
    }

    JButton button(String text, ActionListener action) {

        JButton b = new JButton(text);
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        b.addActionListener(action);
        return b;
    }

    void makeMenu() {

        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBackground(BLUE);

        menu.add(Box.createVerticalGlue());
        menu.add(label("TETRIS", 64, Font.BOLD));
        menu.add(Box.createVerticalStrut(30));

        menu.add(button("Start Game", new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                startGame();
            }
        }));

        menu.add(Box.createVerticalStrut(40));
        menu.add(label("HIGH SCORES", 22, Font.BOLD));
        menu.add(Box.createVerticalStrut(10));

        for (int i = 0; i < menuRows.length; i++) {
            menuRows[i] = scoreLabel();
            menu.add(menuRows[i]);
        }

        menu.add(Box.createVerticalStrut(40));
        menu.add(label("Left / Right move     Down soft drop", 14, Font.PLAIN));
        menu.add(label("Up rotate     Z rotate back     Space hard drop", 14, Font.PLAIN));
        menu.add(Box.createVerticalGlue());
    }

    void makeOver() {

        over.setLayout(new BoxLayout(over, BoxLayout.Y_AXIS));
        over.setBackground(BLUE);

        finalScore.setForeground(Color.WHITE);
        finalScore.setFont(new Font("SansSerif", Font.BOLD, 20));
        finalScore.setAlignmentX(Component.CENTER_ALIGNMENT);

        // name box, only shown when the score is good enough for the list
        nameRow.setBackground(BLUE);
        JLabel nameLabel = new JLabel("New high score! Name:");
        nameLabel.setForeground(Color.WHITE);
        nameRow.add(nameLabel);
        nameRow.add(nameField);
        nameRow.add(saveButton);
        // without this the box stretches up and down to fill the screen
        nameRow.setMaximumSize(new Dimension(500, 40));

        saveButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                HighScores.add(nameField.getText(), lastScore);
                fillRows(overRows);
                nameField.setEnabled(false);
                saveButton.setEnabled(false);
            }
        });

        over.add(Box.createVerticalGlue());
        over.add(label("GAME OVER", 56, Font.BOLD));
        over.add(Box.createVerticalStrut(20));
        over.add(finalScore);
        over.add(Box.createVerticalStrut(20));
        over.add(nameRow);
        over.add(Box.createVerticalStrut(20));
        over.add(label("HIGH SCORES", 22, Font.BOLD));
        over.add(Box.createVerticalStrut(10));

        for (int i = 0; i < overRows.length; i++) {
            overRows[i] = scoreLabel();
            over.add(overRows[i]);
        }

        over.add(Box.createVerticalStrut(30));

        over.add(button("Play Again", new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                startGame();
            }
        }));

        over.add(Box.createVerticalStrut(10));

        over.add(button("Menu", new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                showMenu();
            }
        }));

        over.add(Box.createVerticalGlue());
    }

    // writes the high scores into the 5 labels
    void fillRows(JLabel[] rows) {

        for (int i = 0; i < rows.length; i++) {

            if (i < HighScores.names.size()) {
                rows[i].setText(String.format("%d.  %-10s %7d", i + 1, HighScores.names.get(i), HighScores.scores.get(i)));
            } else {
                rows[i].setText(String.format("%d.  %-10s %7s", i + 1, "---", ""));
            }
        }
    }

    public void showMenu() {

        HighScores.load();
        fillRows(menuRows);
        cards.show(this, "menu");
    }

    public void startGame() {

        // a new Game() resets the board, score, level and the next pieces
        final Game g = new Game();

        // the game runs on its own thread, the screen has to stay free to draw and take keys
        Thread t = new Thread(new Runnable() {

            public void run() {
                while (!Game.gameOver) {
                    g.fallingPiece();
                }
            }
        });
        t.start();

        cards.show(this, "game");
        gamePanel.begin();
    }

    public void showGameOver() {

        int score, lines, level;
        synchronized (Game.class) {
            score = Game.score;
            lines = Game.lines;
            level = Game.currentLevel;
        }
        lastScore = score;

        finalScore.setText("Score " + score + "     Level " + level + "     Lines " + lines);

        HighScores.load();
        boolean good = HighScores.qualifies(score);
        nameRow.setVisible(good);
        nameField.setText("");
        nameField.setEnabled(true);
        saveButton.setEnabled(true);
        fillRows(overRows);

        cards.show(this, "over");

        if (good) {
            nameField.requestFocusInWindow();
        }
    }
}
