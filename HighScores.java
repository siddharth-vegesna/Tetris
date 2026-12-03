import java.io.*;
import java.util.ArrayList;

// the top 5 scores, kept in a text file (highscores.txt) with one "name,score" per line
public class HighScores {

    static final String FILE = "highscores.txt";

    static final int MAX = 5;

    // names.get(i) and scores.get(i) go together, best score first
    static ArrayList<String> names = new ArrayList<String>();
    static ArrayList<Integer> scores = new ArrayList<Integer>();

    // reads the file into the two lists
    public static void load() {

        names.clear();
        scores.clear();

        try {
            BufferedReader in = new BufferedReader(new FileReader(FILE));

            String line;
            while ((line = in.readLine()) != null) {

                int comma = line.lastIndexOf(',');
                if (comma <= 0) {
                    continue;
                }

                try {
                    int score = Integer.parseInt(line.substring(comma + 1).trim());
                    names.add(line.substring(0, comma));
                    scores.add(score);
                } catch (NumberFormatException e) {
                    // a broken line, just skip it
                }
            }

            in.close();

        } catch (IOException e) {
            // no file yet, so there are no scores yet
        }
    }

    // writes the two lists to the file
    public static void save() {

        try {
            PrintWriter out = new PrintWriter(new FileWriter(FILE));

            for (int i = 0; i < names.size(); i++) {
                out.println(names.get(i) + "," + scores.get(i));
            }

            out.close();

        } catch (IOException e) {
            System.out.println("could not save the high scores: " + e.getMessage());
        }
    }

    // is this score good enough to go in the list?
    public static boolean qualifies(int score) {

        if (score <= 0) {
            return false;
        }
        return scores.size() < MAX || score > scores.get(scores.size() - 1);
    }

    // puts the score in the right place, keeps only the best 5, and saves
    public static void add(String name, int score) {

        // no commas (they split the line) and not too long
        name = name.replace(",", "").trim();
        if (name.length() > 10) {
            name = name.substring(0, 10);
        }
        if (name.length() == 0) {
            name = "PLAYER";
        }

        // find the first score that is smaller than this one
        int pos = 0;
        while (pos < scores.size() && scores.get(pos) >= score) {
            pos++;
        }

        names.add(pos, name);
        scores.add(pos, score);

        while (names.size() > MAX) {
            names.remove(names.size() - 1);
            scores.remove(scores.size() - 1);
        }

        save();
    }
}
