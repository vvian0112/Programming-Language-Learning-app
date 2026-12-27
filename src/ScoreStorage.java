// Programming Language Learning App - Quiz Module (TMF 2954 Project)
// Creator: Member 2 (Noami Anak Zainie, 100135)
// Tester : Member 3 (Vivian Ostavia, 101298)

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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

    /** Every result of one user, newest first. */
    default List<QuizResult> getResultsForUser(String name) throws IOException {
        List<QuizResult> mine = new ArrayList<>();
        for (QuizResult r : loadResults()) {
            if (r.getPlayerName().equalsIgnoreCase(name.trim())) {
                mine.add(r);
            }
        }
        Collections.reverse(mine);                     // the file is oldest first
        Collections.sort(mine, new Comparator<QuizResult>() {
            @Override
            public int compare(QuizResult a, QuizResult b) {
                return b.getDate().compareTo(a.getDate());   // dates are yyyy-MM-dd
            }
        });
        return mine;
    }

    /** The best result of each user (highest percentage, newest if tied), best first, at most limit entries. */
    default List<QuizResult> getBestPerUser(int limit) throws IOException {
        Map<String, QuizResult> best = new LinkedHashMap<>();
        for (QuizResult r : loadResults()) {
            String key = r.getPlayerName().toLowerCase();
            QuizResult old = best.get(key);
            if (old == null
                    || r.getPercentage() > old.getPercentage()
                    || (r.getPercentage() == old.getPercentage() && r.getDate().compareTo(old.getDate()) >= 0)) {
                best.put(key, r);
            }
        }
        List<QuizResult> list = new ArrayList<>(best.values());
        Collections.sort(list, new Comparator<QuizResult>() {
            @Override
            public int compare(QuizResult a, QuizResult b) {
                return Double.compare(b.getPercentage(), a.getPercentage());
            }
        });
        return list.size() > limit ? new ArrayList<>(list.subList(0, limit)) : list;
    }
}
