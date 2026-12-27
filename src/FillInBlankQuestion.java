// Programming Language Learning App - Quiz Module (TMF 2954 Project)
// Creator: Member 2 (Noami Anak Zainie, 100135)
// Tester : Member 3 (Vivian Ostavia, 101298)

/** Question where the user types the missing word. Several accepted answers can be given with "|". */
public class FillInBlankQuestion extends Question {

    private final String[] acceptedAnswers;

    public FillInBlankQuestion(String text, String acceptedAnswers, String explanation) {
        super(text, explanation);
        this.acceptedAnswers = acceptedAnswers.split("\\|");
    }

    @Override
    public String getTypeName() { return "Fill in the Blank"; }

    @Override
    public String getCorrectAnswerText() { return acceptedAnswers[0]; }

    /** Ignores capital letters and spaces around the answer. */
    @Override
    public boolean checkAnswer(String answer) {
        if (answer == null) return false;
        String a = answer.trim();
        if (a.isEmpty()) return false;
        for (String accepted : acceptedAnswers) {
            if (a.equalsIgnoreCase(accepted.trim())) return true;
        }
        return false;
    }
}
