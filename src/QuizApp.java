// Programming Language Learning App - Quiz Module (TMF 2954 Project)
// Creator: Member 2 (Noami Anak Zainie, 100135)
// Tester : Member 3 (Vivian Ostavia, 101298)

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Starts the Quiz Module on its own.
 * javac *.java
 * java QuizApp
 * Scores are saved in scores.txt in the folder where the program is run.
 */
public class QuizApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            } catch (Exception e) {
                // use the default look if this fails
            }
            ScoreStorage storage = new FileScoreStorage("scores.txt");
            QuizManager manager = new QuizManager(QuestionBank.getQuestions(), storage);
            Gamification gamification = new Gamification();
            QuizPanel panel = new QuizPanel(manager, storage, gamification);

            JFrame frame = new JFrame("Java Learning App - Quiz");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(panel);
            frame.pack();
            frame.setResizable(false);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
