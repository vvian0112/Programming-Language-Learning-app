// Programming Language Learning App - Quiz Module (TMF 2954 Project)
// Creator: Member 2 (Noami Anak Zainie, 100135)
// Tester : Member 3 (Vivian Ostavia, 101298)

/** Statement that is either true or false. */
public class TrueFalseQuestion extends Question {

    private final boolean correct;

    public TrueFalseQuestion(String text, boolean correct, String explanation) {
        super(text, explanation);
        this.correct = correct;
    }

    @Override
    public String getTypeName() { return "True / False"; }

    @Override
    public String[] getOptions() { return new String[] {"True", "False"}; }

    @Override
    public String getCorrectAnswerText() { return correct ? "True" : "False"; }

    @Override
    public boolean checkAnswer(String answer) {
        if (answer == null) return false;
        String a = answer.trim();
        if (a.equalsIgnoreCase("true") || a.equalsIgnoreCase("t")) return checkAnswer(true);
        if (a.equalsIgnoreCase("false") || a.equalsIgnoreCase("f")) return checkAnswer(false);
        return false;
    }

    /** OVERRIDES the parent version: option 0 = True, option 1 = False. */
    @Override
    public boolean checkAnswer(int choiceIndex) {
        return checkAnswer(choiceIndex == 0);
    }

    /** OVERLOADING: check a boolean answer. */
    public boolean checkAnswer(boolean answer) {
        return answer == correct;
    }
}
