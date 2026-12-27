// Programming Language Learning App - Quiz Module (TMF 2954 Project)
// Creator: Member 2 (Noami Anak Zainie, 100135)
// Tester: Vivian

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Window;
import java.io.IOException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import java.awt.Dialog;
import javax.swing.JDialog;

/**
 * The Quiz Module screen (phone size, 360 x 640). It can run alone (QuizApp)
 * or be placed inside the main window of the whole app by the other members.
 * Screens: start, question, result, high scores.
 */
public class QuizPanel extends JPanel {

    public static final int WIDTH = 360;
    public static final int HEIGHT = 640;

    private static final String START = "start";
    private static final String QUESTION = "question";
    private static final String RESULT = "result";
    private static final String SCORES = "scores";

    private final QuizManager manager;
    private final ScoreStorage storage;

    private final Gamification gamification; // game

    private final String playerName;
    private final CardLayout cards = new CardLayout();
    private final JPanel deck = new JPanel(cards);

    private final JLabel progressLabel = new JLabel();
    private final JLabel typeLabel = new JLabel();
    private final JTextArea questionArea = text(18, Font.BOLD);
    private final JPanel answerPanel = new JPanel();
    private final JLabel feedbackLabel = new JLabel(" ");
    private final JTextArea explanationArea = text(13, Font.PLAIN);
    private final JButton nextButton = button("Next");

    private final JLabel scoreLabel = new JLabel();
    private final JLabel percentLabel = new JLabel();
    private final JLabel messageLabel = new JLabel();
    private final JLabel savedLabel = new JLabel(" ");
    private final JTextArea scoresArea = text(14, Font.PLAIN);
    private String scoresBackCard = START;
    private boolean locked; // true after the current question was answered

    // public QuizPanel(QuizManager manager, ScoreStorage storage) {
    // this.manager = manager;
    // this.storage = storage;
    // setLayout(new BorderLayout());
    // setPreferredSize(new Dimension(WIDTH, HEIGHT));
    // deck.add(buildStart(), START);
    // deck.add(buildQuestion(), QUESTION);
    // deck.add(buildResult(), RESULT);
    // deck.add(buildScores(), SCORES);
    // add(deck, BorderLayout.CENTER);
    // cards.show(deck, START);
    // }

    public QuizPanel(QuizManager manager, ScoreStorage storage) {
        this(manager, storage, "Player", null);
    }

    public QuizPanel(QuizManager manager, ScoreStorage storage,
            Gamification gamification) {
        this(manager, storage, "Player", gamification);
    }

    public QuizPanel(QuizManager manager, ScoreStorage storage,
            String playerName) {
        this(manager, storage, playerName, null);
    }

    public QuizPanel(QuizManager manager, ScoreStorage storage,
            String playerName, Gamification gamification) {

        this.manager = manager;
        this.storage = storage;
        this.gamification = gamification;

        this.playerName = (playerName == null || playerName.trim().isEmpty())
                ? "Player"
                : playerName.trim();

        if (this.gamification != null) {
            this.manager.addListener(this.gamification);
        }

        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(WIDTH, HEIGHT));

        deck.add(buildStart(), START);
        deck.add(buildQuestion(), QUESTION);
        deck.add(buildResult(), RESULT);
        deck.add(buildScores(), SCORES);

        add(deck, BorderLayout.CENTER);
        cards.show(deck, START);
    }

    // ---------------------------------------------------------------- screens

    private JPanel buildStart() {
        JPanel p = page();
        JLabel title = new JLabel("Java Quiz", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 34));
        title.setForeground(Theme.PRIMARY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel sub = new JLabel("Test what you learned!", SwingConstants.CENTER);
        sub.setFont(new Font("SansSerif", Font.PLAIN, 15));
        sub.setForeground(Theme.TEXT);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel who = new JLabel("Playing as " + playerName, SwingConstants.CENTER);
        who.setName("playerLabel");
        who.setFont(new Font("SansSerif", Font.PLAIN, 14));
        who.setForeground(Theme.TEXT);
        who.setAlignmentX(Component.CENTER_ALIGNMENT);
        JButton start = button("Start Quiz");
        start.setName("startButton");
        start.addActionListener(e -> startQuiz());
        JButton scores = button("My Scores");
        scores.setName("myScoresButton");
        scores.setBackground(Theme.ACCENT);
        scores.setForeground(Theme.TEXT);
        scores.addActionListener(e -> showMyScores(START));
        JButton back = button("Back");
        back.setName("startBackButton");
        back.setBackground(Theme.ACCENT);
        back.setForeground(Theme.TEXT);
        back.addActionListener(e -> leaveToDashboard());

        p.add(gap(70));
        p.add(title);
        p.add(gap(8));
        p.add(sub);
        p.add(gap(16));
        p.add(who);
        p.add(gap(50));
        p.add(start);
        p.add(gap(12));
        p.add(scores);
        p.add(gap(12));
        p.add(back);
        return p;
    }

    private JPanel buildQuestion() {
        JPanel p = new JPanel(new BorderLayout(0, 8));
        p.setBackground(Theme.BACKGROUND);
        p.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JPanel top = new JPanel(new GridLayout(2, 1));
        top.setOpaque(false);
        progressLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        progressLabel.setForeground(Theme.PRIMARY);
        progressLabel.setName("progressLabel");
        typeLabel.setFont(new Font("SansSerif", Font.ITALIC, 13));
        typeLabel.setForeground(Theme.TEXT);
        typeLabel.setName("typeLabel");
        top.add(progressLabel);
        top.add(typeLabel);

        questionArea.setName("questionArea");
        JPanel qCard = new JPanel(new BorderLayout());
        qCard.setBackground(Theme.CARD);
        qCard.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        qCard.add(questionArea, BorderLayout.CENTER);

        JPanel north = new JPanel(new BorderLayout(0, 8));
        north.setOpaque(false);
        north.add(top, BorderLayout.NORTH);
        north.add(qCard, BorderLayout.CENTER);

        answerPanel.setOpaque(false);
        answerPanel.setLayout(new BoxLayout(answerPanel, BoxLayout.Y_AXIS));

        feedbackLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        feedbackLabel.setName("feedbackLabel");
        explanationArea.setName("explanationArea");
        nextButton.setName("nextButton");
        nextButton.setVisible(false);
        nextButton.addActionListener(e -> next());
        JButton back = button("Back");
        back.setName("questionBackButton");
        back.setBackground(Theme.ACCENT);
        back.setForeground(Theme.TEXT);
        back.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        back.addActionListener(e -> confirmLeaveQuiz());


        JPanel buttons = new JPanel(new GridLayout(2, 1, 0, 6));
        buttons.setOpaque(false);
        buttons.add(nextButton);
        buttons.add(back);

        JPanel south = new JPanel(new BorderLayout(0, 6));
        south.setOpaque(false);
        south.add(feedbackLabel, BorderLayout.NORTH);
        south.add(explanationArea, BorderLayout.CENTER);
        south.add(buttons, BorderLayout.SOUTH);

        p.add(north, BorderLayout.NORTH);
        p.add(answerPanel, BorderLayout.CENTER);
        p.add(south, BorderLayout.SOUTH);
        return p;
    }

    private JPanel buildResult() {
        JPanel p = page();
        JLabel head = new JLabel("Quiz Finished!");
        head.setFont(new Font("SansSerif", Font.BOLD, 26));
        head.setForeground(Theme.PRIMARY);
        head.setAlignmentX(Component.CENTER_ALIGNMENT);
        scoreLabel.setFont(new Font("SansSerif", Font.BOLD, 48));
        scoreLabel.setForeground(Theme.TEXT);
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        scoreLabel.setName("scoreLabel");
        percentLabel.setFont(new Font("SansSerif", Font.PLAIN, 20));
        percentLabel.setForeground(Theme.TEXT);
        percentLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        percentLabel.setName("percentLabel");
        messageLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        messageLabel.setForeground(Theme.ACCENT.darker());
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        messageLabel.setName("messageLabel");
        savedLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        savedLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        savedLabel.setName("savedLabel");
        JButton again = button("Play Again");
        again.setName("playAgainButton");
        again.addActionListener(e -> {
            cards.show(deck, START);
        });
        JButton scores = button("My Scores");
        scores.setName("resultMyScoresButton");
        scores.setBackground(Theme.ACCENT);
        scores.setForeground(Theme.TEXT);
        scores.addActionListener(e -> showMyScores(RESULT));
        JButton back = button("Back");
        back.setName("resultBackButton");
        back.setBackground(Theme.ACCENT);
        back.setForeground(Theme.TEXT);
        back.addActionListener(e -> leaveToDashboard());

        p.add(gap(50));
        p.add(head);
        p.add(gap(24));
        p.add(scoreLabel);
        p.add(gap(4));
        p.add(percentLabel);
        p.add(gap(20));
        p.add(messageLabel);
        p.add(gap(8));
        p.add(savedLabel);
        p.add(gap(28));
        p.add(again);
        p.add(gap(12));
        p.add(scores);
        p.add(gap(12));
        p.add(back);
        return p;
    }

    private JPanel buildScores() {
        JPanel p = new JPanel(new BorderLayout(0, 12));
        p.setBackground(Theme.BACKGROUND);
        p.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        JLabel head = new JLabel("My Scores", SwingConstants.CENTER);
        head.setFont(new Font("SansSerif", Font.BOLD, 26));
        head.setForeground(Theme.PRIMARY);
        scoresArea.setName("scoresArea");
        scoresArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(scoresArea);
        JButton back = button("Back");
        back.setName("backButton");
        back.addActionListener(e -> cards.show(deck, scoresBackCard));
        p.add(head, BorderLayout.NORTH);
        p.add(scroll, BorderLayout.CENTER);
        p.add(back, BorderLayout.SOUTH);
        return p;
    }

    // ---------------------------------------------------------------- actions

    private void startQuiz() {
        manager.startQuiz(playerName);
        showQuestion();
        cards.show(deck, QUESTION);
    }

    private void showQuestion() {
        Question q = manager.getCurrentQuestion();
        progressLabel.setText("Question " + manager.getQuestionNumber() + " of " + manager.getTotalQuestions()
                + "     Score: " + manager.getScore());
        typeLabel.setText(q.getTypeName());
        questionArea.setText(q.getText());
        feedbackLabel.setText(" ");
        explanationArea.setText("");
        nextButton.setVisible(false);
        locked = false;
        answerPanel.removeAll();

        String[] options = q.getOptions(); // buttons, or null for a typed answer
        if (options != null) {
            for (int i = 0; i < options.length; i++) {
                final int choice = i;
                JButton b = button(options[i]);
                b.setName("option" + i);
                b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
                b.addActionListener(e -> {
                    if (locked)
                        return;
                    answered(manager.submitAnswer(choice), b);
                });
                answerPanel.add(b);
                answerPanel.add(gap(8));
            }
        } else {
            JTextField field = new JTextField();
            field.setName("answerField");
            field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
            JButton submit = button("Submit");
            submit.setName("submitButton");
            submit.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
            submit.addActionListener(e -> {
                if (locked)
                    return;
                field.setEditable(false);
                answered(manager.submitAnswer(field.getText()), null);
            });
            field.addActionListener(e -> submit.doClick());
            answerPanel.add(field);
            answerPanel.add(gap(8));
            answerPanel.add(submit);
        }
        answerPanel.revalidate();
        answerPanel.repaint();
    }

    private void answered(boolean correct, JButton chosen) {
        locked = true; // ignore further clicks on this question
        Question q = manager.getCurrentQuestion();
        for (Component c : answerPanel.getComponents()) {
            if (c instanceof JButton && ((JButton) c).getText().equals(q.getCorrectAnswerText())) {
                c.setBackground(Theme.CORRECT); // show the right option in green
            }
        }
        if (chosen != null && !correct) {
            chosen.setBackground(Theme.WRONG); // show the wrong choice in red
        }
        if (correct) {
            feedbackLabel.setText("Correct!");
            feedbackLabel.setForeground(Theme.CORRECT);
        } else {
            feedbackLabel.setText("Wrong. Answer: " + q.getCorrectAnswerText());
            feedbackLabel.setForeground(Theme.WRONG);
        }
        explanationArea.setText(q.getExplanation());
        progressLabel.setText("Question " + manager.getQuestionNumber() + " of " + manager.getTotalQuestions()
                + "     Score: " + manager.getScore());
        nextButton.setText(manager.hasMoreQuestions() ? "Next" : "See Results");
        nextButton.setVisible(true);
    }

    private void next() {
        if (manager.hasMoreQuestions()) {
            manager.advance();
            showQuestion();
        } else {
            QuizResult r = manager.finishQuiz();
            scoreLabel.setText(r.getCorrect() + " / " + r.getTotal());
            percentLabel.setText(Math.round(r.getPercentage()) + "%");
            messageLabel.setText(r.getMessage());
            if (manager.getSaveError() == null) {
                savedLabel.setText("Score saved");
                savedLabel.setForeground(Theme.CORRECT);
            } else {
                savedLabel.setText(manager.getSaveError());
                savedLabel.setForeground(Theme.WRONG);
            }
            cards.show(deck, RESULT);
        }
    }

    /** Only this user's results, newest first, without a name column. */
    private void showMyScores(String backTo) {
        scoresBackCard = backTo;
        StringBuilder sb = new StringBuilder();
        try {
            List<QuizResult> mine = storage.getResultsForUser(playerName);
            if (mine.isEmpty()) {
                sb.append("No scores yet");
            }
            for (QuizResult r : mine) {
                sb.append(String.format("%-7s %4d%%   %s%n",
                        r.getCorrect() + "/" + r.getTotal(), Math.round(r.getPercentage()), r.getDate()));
            }
        } catch (IOException e) {
            sb.append("Could not read scores: ").append(e.getMessage());
        }
        scoresArea.setText(sb.toString());
        cards.show(deck, SCORES);
    }

    /** Ask before leaving a quiz in progress. */
    private void confirmLeaveQuiz() {

        Window parentWindow = SwingUtilities.getWindowAncestor(this);

        JDialog dialog = new JDialog(
                parentWindow,
                "Leave Quiz?",
                Dialog.ModalityType.APPLICATION_MODAL);

        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setSize(320, 190);
        dialog.setResizable(false);
        dialog.setLayout(new BorderLayout(10, 10));

        JPanel messagePanel = new JPanel(new BorderLayout());
        messagePanel.setBackground(Theme.BACKGROUND);
        messagePanel.setBorder(
                BorderFactory.createEmptyBorder(20, 15, 10, 15));

        JLabel message = new JLabel(
                "<html><center>"
                        + "<b>Are you sure you want to leave the quiz?</b>"
                        + "<br><br>"
                        + "Your current quiz progress will be lost."
                        + "</center></html>",
                SwingConstants.CENTER);

        message.setFont(new Font("SansSerif", Font.PLAIN, 13));
        message.setForeground(Theme.TEXT);

        messagePanel.add(message, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 12, 0));
        buttonPanel.setBackground(Theme.BACKGROUND);
        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(5, 20, 15, 20));

        JButton yesButton = button("Yes, Leave");
        JButton noButton = button("Stay");

        yesButton.addActionListener(e -> {
            dialog.dispose();
            leaveToDashboard();
        });

        noButton.addActionListener(e -> dialog.dispose());

        buttonPanel.add(yesButton);
        buttonPanel.add(noButton);

        dialog.add(messagePanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);

        dialog.getRootPane().setDefaultButton(noButton);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    /**
     * Close the quiz dialog and return to the Dashboard, or close the standalone
     * quiz window.
     */
    private void leaveToDashboard() {
        Window window = SwingUtilities.getWindowAncestor(this);
        if (window != null) {
            window.dispose();
        }
    }

    // ---------------------------------------------------------------- helpers

    private static JPanel page() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(Theme.BACKGROUND);
        p.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));
        return p;
    }

    private static Component gap(int height) {
        return javax.swing.Box.createVerticalStrut(height);
    }

    private static JTextArea text(int size, int style) {
        JTextArea t = new JTextArea();
        t.setEditable(false);
        t.setLineWrap(true);
        t.setWrapStyleWord(true);
        t.setOpaque(false);
        t.setFont(new Font("SansSerif", style, size));
        t.setForeground(Theme.TEXT);
        return t;
    }

    private static JButton button(String label) {
        JButton b = new JButton(label);
        b.setBackground(Theme.PRIMARY);
        b.setForeground(Color.WHITE);
        b.setOpaque(true);
        b.setFont(new Font("SansSerif", Font.BOLD, 14));
        b.setFocusPainted(false);
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        b.setMaximumSize(new Dimension(260, 40));
        return b;
    }
}
