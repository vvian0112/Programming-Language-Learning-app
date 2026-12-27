// Programming Language Learning App - Quiz Module (TMF 2954 Project)
// Creator: Member 2 (Noami Anak Zainie, 100135)
// Tester : Member 3 (Vivian Ostavia, 101298)

/** Question with several options and exactly one correct option. */
public class MultipleChoiceQuestion extends Question {

    private final String[] options;
    private final int correctIndex;

    public MultipleChoiceQuestion(String text, String[] options, int correctIndex, String explanation) {
        super(text, explanation);
        this.options = options.clone();
        this.correctIndex = correctIndex;
    }

    @Override
    public String getTypeName() { return "Multiple Choice"; }

    @Override
    public String[] getOptions() { return options.clone(); }

    @Override
    public String getCorrectAnswerText() { return options[correctIndex]; }

    /** Accepts the option number ("2") or the option text. */
    @Override
    public boolean checkAnswer(String answer) {
        if (answer == null) return false;
        String a = answer.trim();
        try {
            return checkAnswer(Integer.parseInt(a));
        } catch (NumberFormatException e) {
            return a.equalsIgnoreCase(options[correctIndex]);
        }
    }

    /** OVERRIDES the parent version: compare the option number directly. */
    @Override
    public boolean checkAnswer(int choiceIndex) {
        return choiceIndex == correctIndex;
    }
}
