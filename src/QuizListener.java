// Programming Language Learning App - Quiz Module (TMF 2954 Project)
// Creator: Member 2 (Noami Anak Zainie, 100135)
// Tester : Member 3 (Vivian Ostavia, 101298)

/**
 * INTERFACE: lets other modules react to the quiz.
 * The Gamification Module (Member 3) can implement this to give points, stars and badges,
 * and the Learning Module (Member 1) can use it to know when a quiz was completed.
 */
public interface QuizListener {

    /** Called after every answer. */
    default void onAnswered(Question question, boolean correct) { }

    /** Called once when the quiz is finished and the result has been created. */
    void onQuizFinished(QuizResult result);
}
