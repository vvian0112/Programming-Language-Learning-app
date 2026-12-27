// Programming Language Learning App - Quiz Module (TMF 2954 Project)
// Creator: Member 2 (Noami Anak Zainie, 100135)
// Tester : Member 3 (Vivian Ostavia, 101298)

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/** Saves scores in a plain text file, one line per attempt:  name|correct|total|date */
public class FileScoreStorage implements ScoreStorage {

    private final File file;

    public FileScoreStorage() {
        this("scores.txt");
    }

    public FileScoreStorage(String fileName) {
        this.file = new File(fileName);
    }

    @Override
    public void saveResult(QuizResult r) throws IOException {
        String name = r.getPlayerName().replace("|", " ").replace("\n", " ").trim();
        try (PrintWriter out = new PrintWriter(new FileWriter(file, true))) {   // true = append
            out.println(name + "|" + r.getCorrect() + "|" + r.getTotal() + "|" + r.getDate());
        }
    }

    @Override
    public List<QuizResult> loadResults() throws IOException {
        List<QuizResult> results = new ArrayList<>();
        if (!file.exists()) return results;                // no scores yet
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = in.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length != 4) continue;               // skip damaged lines
                try {
                    results.add(new QuizResult(p[0], Integer.parseInt(p[1]), Integer.parseInt(p[2]), p[3]));
                } catch (NumberFormatException e) {
                    // skip damaged line
                }
            }
        }
        return results;
    }
}
