// Programming Language Learning App - Quiz Module (TMF 2954 Project)
// Creator: Member 2 (Noami Anak Zainie, 100135)
// Tester : Member 3 (Vivian Ostavia, 101298)

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.IOException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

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

    private final CardLayout cards = new CardLayout();
    private final JPanel deck = new JPanel(cards);

    private final JTextField nameField = new JTextField();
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

    public QuizPanel(QuizManager manager, ScoreStorage storage, Gamification gamification) {
        this.manager = manager;
        this.storage = storage;

        this.gamification = gamification;
        this.manager.addListener(gamification);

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
        JLabel ask = new JLabel("Your name:");
        ask.setForeground(Theme.TEXT);
        ask.setAlignmentX(Component.CENTER_ALIGNMENT);
        nameField.setName("nameField");
        nameField.setMaximumSize(new Dimension(260, 34));
        nameField.setHorizontalAlignment(SwingConstants.CENTER);
        JButton start = button("Start Quiz");
        start.setName("startButton");
        start.addActionListener(e -> startQuiz());
        JButton scores = button("High Scores");
        scores.setName("scoresButton");
        scores.setBackground(Theme.ACCENT);
        scores.setForeground(Theme.TEXT);
        scores.addActionListener(e -> showScores(START));

        p.add(gap(80));
        p.add(title);
        p.add(gap(8));
        p.add(sub);
        p.add(gap(50));
        p.add(ask);
        p.add(gap(6));
        p.add(nameField);
        p.add(gap(24));
        p.add(start);
        p.add(gap(12));
        p.add(scores);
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

        JPanel south = new JPanel(new BorderLayout(0, 6));
        south.setOpaque(false);
        south.add(feedbackLabel, BorderLayout.NORTH);
        south.add(explanationArea, BorderLayout.CENTER);
        south.add(nextButton, BorderLayout.SOUTH);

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
        JButton scores = button("High Scores");
        scores.setName("resultScoresButton");
        scores.setBackground(Theme.ACCENT);
        scores.setForeground(Theme.TEXT);
        scores.addActionListener(e -> showScores(RESULT));

        p.add(gap(70));
        p.add(head);
        p.add(gap(30));
        p.add(scoreLabel);
        p.add(gap(4));
        p.add(percentLabel);
        p.add(gap(24));
        p.add(messageLabel);
        p.add(gap(8));
        p.add(savedLabel);
        p.add(gap(40));
        p.add(again);
        p.add(gap(12));
        p.add(scores);
        return p;
    }

    private JPanel buildScores() {
        JPanel p = new JPanel(new BorderLayout(0, 12));
        p.setBackground(Theme.BACKGROUND);
        p.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        JLabel head = new JLabel("High Scores", SwingConstants.CENTER);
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
        manager.startQuiz(nameField.getText());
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

    private void showScores(String backTo) {
        scoresBackCard = backTo;
        StringBuilder sb = new StringBuilder();
        try {
            List<QuizResult> top = storage.getTopResults(10);
            if (top.isEmpty()) {
                sb.append("No scores yet. Play a quiz first!");
            }
            int rank = 1;
            for (QuizResult r : top) {
                sb.append(rank++).append(". ").append(r).append("\n");
            }
        } catch (IOException e) {
            sb.append("Could not read scores: ").append(e.getMessage());
        }
        scoresArea.setText(sb.toString());
        cards.show(deck, SCORES);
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
