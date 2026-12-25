// Programming Language Learning App - Quiz Module (TMF 2954 Project)
// Creator: Member 2 (Noami Anak Zainie, 100135)
// Tester : Member 3 (Vivian Ostavia, 101298)

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Runs one quiz: shuffles the questions, checks answers, counts the score,
 * creates the result, saves it and tells the listeners (other modules).
 * It has no GUI code, so it can be tested without any window.
 */
public class QuizManager {

    private final List<Question> allQuestions;
    private final ScoreStorage storage;
    private final List<QuizListener> listeners = new ArrayList<>();
    private final Random random;

    private List<Question> current = new ArrayList<>();
    private String playerName = "Player";
    private int index;
    private int score;
    private boolean answered;
    private String saveError;

    public QuizManager(List<Question> questions, ScoreStorage storage) {
        this(questions, storage, new Random());
    }

    /** Constructor with a fixed Random so tests can repeat the same order. */
    public QuizManager(List<Question> questions, ScoreStorage storage, Random random) {
        this.allQuestions = new ArrayList<>(questions);
        this.storage = storage;
        this.random = random;
    }

    public void addListener(QuizListener listener) {
        listeners.add(listener);
    }

    /** Start a new attempt: reset the score and shuffle the questions. */
    public void startQuiz(String name) {
        playerName = (name == null || name.trim().isEmpty()) ? "Player" : name.trim();
        current = new ArrayList<>(allQuestions);
        Collections.shuffle(current, random);
        index = 0;
        score = 0;
        answered = false;
        saveError = null;
    }

    public Question getCurrentQuestion() { return current.get(index); }

    /** Question number shown to the user (1-based). */
    public int getQuestionNumber() { return index + 1; }

    public int getTotalQuestions() { return current.size(); }

    public int getScore() { return score; }

    public String getPlayerName() { return playerName; }

    /** Message if the score could not be saved, otherwise null. */
    public String getSaveError() { return saveError; }

    /** Submit a text answer for the current question. Only the first answer counts. */
    public boolean submitAnswer(String answer) {
        return record(getCurrentQuestion().checkAnswer(answer));
    }

    /** OVERLOADING: submit an option number for the current question. */
    public boolean submitAnswer(int choiceIndex) {
        return record(getCurrentQuestion().checkAnswer(choiceIndex));
    }

    private boolean record(boolean correct) {
        if (answered) return false;               // ignore a second answer to the same question
        answered = true;
        if (correct) score++;
        for (QuizListener l : listeners) {
            l.onAnswered(getCurrentQuestion(), correct);
        }
        return correct;
    }

    public boolean hasMoreQuestions() { return index + 1 < current.size(); }

    /** Move to the next question. */
    public void advance() {
        if (hasMoreQuestions()) {
            index++;
            answered = false;
        }
    }

    /** Finish the quiz: build the result, save it to the file, and notify the listeners. */
    public QuizResult finishQuiz() {
        QuizResult result = new QuizResult(playerName, score, current.size());
        try {
            storage.saveResult(result);
        } catch (IOException e) {
            saveError = "Score could not be saved: " + e.getMessage();
        }
        for (QuizListener l : listeners) {
            l.onQuizFinished(result);
        }
        return result;
    }
}
