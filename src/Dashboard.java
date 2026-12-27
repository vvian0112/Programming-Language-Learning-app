// Programming Language Learning App - Dashboard Module (TMF 2954 Project)
// Creator: Vivian Ostavia, 101298
// Purpose: Provides the main application dashboard, displaying learning
// progress, quiz information, gamification points, stars, and navigation
// to the Learning Module, Quiz Module, and Logout functionality.

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    private JLabel pointsValueLabel;
    private JLabel starsValueLabel;
    private JLabel welcomeLabel;
    private User currentUser;
    private UserStorage userStorage;
    // Colour palette
    private final Color PINK = Color.decode("#FB699F");
    private final Color SOFT_PINK = Color.decode("#FE9FC6");
    private final Color BLUSH = Color.decode("#FFE8F0");
    private final Color GREEN = Color.decode("#4ADD82");
    private final Color WHITE = Color.WHITE;
    private final Color DARK = Color.decode("#333333");
    private final Color GREY = Color.decode("#888888");
    private final Gamification gamification = new Gamification();
    // Quiz and Leaderboard
    private final ScoreStorage scoreStorage = new FileScoreStorage("scores.txt");
    private LeaderboardPanel leaderboard;
    private JLabel quizScoreLabel;

    public Dashboard(User user, UserStorage storage) {

        this.currentUser = user;
        this.userStorage = storage;

        setTitle("Java Learning Application - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        AppConfig.applyWindowSettings(this);
        add(createHeader(), BorderLayout.NORTH);
        // Scroll the main content so the leaderboard at the bottom can be reached
        JScrollPane scroll = new JScrollPane(createMainContent());
        scroll.setBorder(null);
        scroll.getViewport().setScrollMode(JViewport.SIMPLE_SCROLL_MODE);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);
        add(createBottomNavigation(), BorderLayout.SOUTH);
        refreshGamificationDisplay();
    }

    // Header
    private JPanel createHeader() {

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(PINK);
        header.setBorder(BorderFactory.createEmptyBorder(
                18, 18, 18, 18));
        JLabel logo = new JLabel("JAVA LEARNING");
        logo.setFont(new Font("Arial", Font.BOLD, 12));
        logo.setForeground(WHITE);
        welcomeLabel = new JLabel(
                "Welcome, " + currentUser.getUsername() + "!");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 22));
        welcomeLabel.setForeground(WHITE);
        JLabel subtitle = new JLabel(
                "Ready to continue your Java journey?");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 11));
        subtitle.setForeground(WHITE);
        header.add(logo);
        header.add(Box.createVerticalStrut(10));
        header.add(welcomeLabel);
        header.add(Box.createVerticalStrut(5));
        header.add(subtitle);

        return header;
    }

    // Main content
    private JPanel createMainContent() {

        JPanel main = new JPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setBackground(BLUSH);
        main.setBorder(BorderFactory.createEmptyBorder(
                15, 15, 15, 15));
        // Section title
        JLabel overviewTitle = new JLabel("Your Overview");
        overviewTitle.setFont(new Font("Arial", Font.BOLD, 17));
        overviewTitle.setForeground(DARK);
        overviewTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        main.add(overviewTitle);
        main.add(Box.createVerticalStrut(12));

        // Summary cards
        JPanel cards = new JPanel(new GridLayout(2, 2, 10, 10));
        cards.setBackground(BLUSH);
        cards.setMaximumSize(new Dimension(Integer.MAX_VALUE, 175));
        cards.setAlignmentX(Component.LEFT_ALIGNMENT);

        cards.add(createCard("Lessons", "0 / 10", PINK));

        JPanel quizCard = createCard(
                "Quiz Score", latestQuizScore(), GREEN);
        quizScoreLabel = (JLabel) quizCard.getComponent(2);
        cards.add(quizCard);

        cards.add(createCard("Total Points", "0", SOFT_PINK));
        cards.add(createCard("Total Stars", "0", GREEN));

        main.add(cards);
        main.add(Box.createVerticalStrut(18));

        // Learning progress
        JPanel progressPanel = new JPanel();
        progressPanel.setLayout(new BoxLayout(
                progressPanel, BoxLayout.Y_AXIS));
        progressPanel.setBackground(WHITE);
        progressPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(SOFT_PINK, 1),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));
        progressPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel progressTitle = new JLabel("Learning Progress");
        progressTitle.setFont(new Font("Arial", Font.BOLD, 15));
        progressTitle.setForeground(DARK);
        JLabel progressText = new JLabel("Overall Completion: 0%");
        progressText.setFont(new Font("Arial", Font.PLAIN, 12));
        progressText.setForeground(GREY);
        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setValue(0);
        progressBar.setStringPainted(true);
        progressBar.setForeground(GREEN);
        progressBar.setBackground(BLUSH);
        progressBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 16));
        JButton continueButton = new JButton("Continue Learning");
        styleMainButton(continueButton);
        continueButton.addActionListener(e -> openLearning());
        progressPanel.add(progressTitle);
        progressPanel.add(Box.createVerticalStrut(12));
        progressPanel.add(progressText);
        progressPanel.add(Box.createVerticalStrut(8));
        progressPanel.add(progressBar);
        progressPanel.add(Box.createVerticalStrut(15));
        progressPanel.add(continueButton);

        // Center content
        JPanel center = new JPanel(new BorderLayout(15, 20));
        center.setOpaque(false);
        center.add(cards, BorderLayout.NORTH);
        center.add(progressPanel, BorderLayout.CENTER);

        leaderboard = new LeaderboardPanel(scoreStorage);
        center.add(leaderboard, BorderLayout.SOUTH);

        main.add(center, BorderLayout.CENTER);

        return main;
    }

    // Summary card
    private JPanel createCard(String title, String value, Color accent) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, accent),
                BorderFactory.createEmptyBorder(12, 10, 10, 8)));
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        titleLabel.setForeground(GREY);
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 21));
        valueLabel.setForeground(accent);

        if (title.equals("Total Points")) {
            pointsValueLabel = valueLabel;
        }

        if (title.equals("Total Stars")) {
            starsValueLabel = valueLabel;
        }

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(12));
        card.add(valueLabel);

        return card;
    }

    // Main button styling
    private void styleMainButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(WHITE);
        button.setBackground(PINK);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // Bottom navigation
    private JPanel createBottomNavigation() {

        JPanel navigation = new JPanel(new GridLayout(1, 4, 0, 0));

        navigation.setBackground(WHITE);
        navigation.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, SOFT_PINK),
                BorderFactory.createEmptyBorder(8, 3, 8, 3)));

        JButton dashboardButton = createNavButton("⌂", "Home");
        JButton learningButton = createNavButton("▤", "Learn");
        JButton quizButton = createNavButton("✎", "Quiz");
        JButton logoutButton = createNavButton("↪", "Logout");

        dashboardButton.setForeground(PINK);
        learningButton.addActionListener(e -> openLearning());
        quizButton.addActionListener(e -> openQuiz());
        logoutButton.addActionListener(
                e -> Logout.logout(this, userStorage));
        navigation.add(dashboardButton);
        navigation.add(learningButton);
        navigation.add(quizButton);
        navigation.add(logoutButton);

        return navigation;
    }

    // Navigation button styling
    private JButton createNavButton(String icon, String text) {

        JButton button = new JButton();

        button.setLayout(new BoxLayout(button, BoxLayout.Y_AXIS));
        button.setBackground(WHITE);
        button.setForeground(DARK);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 20));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel textLabel = new JLabel(text);
        textLabel.setFont(new Font("Arial", Font.BOLD, 11));
        textLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        button.add(Box.createVerticalGlue());
        button.add(iconLabel);
        button.add(Box.createVerticalStrut(3));
        button.add(textLabel);
        button.add(Box.createVerticalGlue());

        return button;
    }

    // Refresh gamification information
    private void refreshGamificationDisplay() {

        pointsValueLabel.setText(
                String.valueOf(gamification.getTotalPoints()));
        starsValueLabel.setText(
                String.valueOf(gamification.getTotalStars()));
    }

    // Open Learning Module
    private void openLearning() {

        LearningModule learning = new LearningModule();
        learning.setVisible(true);
    }

    // Open Quiz Module
    private void openQuiz() {

        QuizManager manager = new QuizManager(
                QuestionBank.getQuestions(), scoreStorage);

        JDialog dialog = new JDialog(this, "Quiz", true);

        dialog.setContentPane(
                new QuizPanel(
                        manager,
                        scoreStorage,
                        currentUser.getUsername(),
                        gamification));

        AppConfig.applyDialogSettings(dialog);
        dialog.setVisible(true);

        leaderboard.refresh();
        quizScoreLabel.setText(latestQuizScore());

        refreshGamificationDisplay();
    }

    // Latest quiz percentage of the logged-in user
    private String latestQuizScore() {
        try {
            java.util.List<QuizResult> mine = scoreStorage.getResultsForUser(
                    currentUser.getUsername());

            if (!mine.isEmpty()) {
                return Math.round(
                        mine.get(0).getPercentage()) + "%";
            }
        } catch (java.io.IOException e) {
            // Keep 0% if scores cannot be read.
        }

        return "0%";
    }

    // Run application
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Login().setVisible(true);
        });
    }
}
