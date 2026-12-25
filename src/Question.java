// Programming Language Learning App - Quiz Module (TMF 2954 Project)
// Creator: Member 2 (Noami Anak Zainie, 100135)
// Tester : Member 3 (Vivian Ostavia, 101298)

/**
 * Abstract parent of every quiz question (ABSTRACTION + INHERITANCE).
 * Each question type extends this class and decides for itself how an answer is checked.
 */
public abstract class Question {

    private final String text;
    private final String explanation;

    protected Question(String text, String explanation) {
        this.text = text;
        this.explanation = explanation;
    }

    public String getText() { return text; }

    public String getExplanation() { return explanation; }

    /** Name of the question type, shown on the screen (overridden by each subclass). */
    public abstract String getTypeName();

    /** The correct answer as text, shown after the user answers. */
    public abstract String getCorrectAnswerText();

    /** Check a typed / text answer. */
    public abstract boolean checkAnswer(String answer);

    /** OVERLOADING: check an answer given as an option number (0, 1, 2 ...). */
    public boolean checkAnswer(int choiceIndex) {
        return checkAnswer(String.valueOf(choiceIndex));
    }

    /** Options to show as buttons, or null when the user must type the answer. */
    public String[] getOptions() { return null; }

    @Override
    public String toString() {
        return "[" + getTypeName() + "] " + text;
    }
}
