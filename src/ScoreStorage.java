// Programming Language Learning App - Quiz Module (TMF 2954 Project)
// Creator: Member 2 (Noami Anak Zainie, 100135)
// Tester : Member 3 (Vivian Ostavia, 101298)

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** INTERFACE: how quiz scores are saved and loaded. Any storage (text file, database) can implement it. */
public interface ScoreStorage {

    /** Save one result permanently. */
    void saveResult(QuizResult result) throws IOException;

    /** Load every saved result (oldest first). */
    List<QuizResult> loadResults() throws IOException;

    /** The best results, highest percentage first. Uses loadResults(), so every storage gets it for free. */
    default List<QuizResult> getTopResults(int count) throws IOException {
        List<QuizResult> all = new ArrayList<>(loadResults());
        Collections.sort(all, new Comparator<QuizResult>() {
            @Override
            public int compare(QuizResult a, QuizResult b) {
                return Double.compare(b.getPercentage(), a.getPercentage());
            }
        });
        return all.size() > count ? new ArrayList<>(all.subList(0, count)) : all;
    }
}
