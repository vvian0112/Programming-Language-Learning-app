// Programming Language Learning App - Quiz Module (TMF 2954 Project)
// Creator: Member 2 (Noami Anak Zainie, 100135)
// Tester : Member 3 (Vivian Ostavia, 101298)

import java.time.LocalDate;

/** The final result of one quiz attempt: who played, the score, and the motivational message. */
public class QuizResult {

    private final String playerName;
    private final int correct;
    private final int total;
    private final String date;

    /** Result for today. */
    public QuizResult(String playerName, int correct, int total) {
        this(playerName, correct, total, LocalDate.now().toString());   // OVERLOADED constructor
    }

    public QuizResult(String playerName, int correct, int total, String date) {
        this.playerName = playerName;
        this.correct = correct;
        this.total = total;
        this.date = date;
    }

    public String getPlayerName() { return playerName; }
    public int getCorrect() { return correct; }
    public int getTotal() { return total; }
    public String getDate() { return date; }

    /** Score as a percentage (0 - 100). */
    public double getPercentage() {
        return total == 0 ? 0 : correct * 100.0 / total;
    }

    /** Motivational message for this result. */
    public String getMessage() {
        return getMessage(getPercentage());                              // OVERLOADED method
    }

    /** Motivational message for any percentage, following the project scale. */
    public static String getMessage(double percentage) {
        if (percentage >= 80) return "Outstanding!";
        if (percentage >= 60) return "That's good!";
        if (percentage >= 40) return "Good try!";
        if (percentage >= 20) return "You can do better!";
        return "Don't give up!";
    }

    @Override
    public String toString() {
        return playerName + "  " + correct + "/" + total
                + " (" + Math.round(getPercentage()) + "%)  " + date;
    }
}
