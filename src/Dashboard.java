
// Programming Language Learning App - Dashboard Module (TMF 2954 Project)
// Creator: Vivian Ostavia (101298)
// Purpose: Provides the main application dashboard, displaying learning
// progress, quiz information, gamification points, stars, and navigation.
// Tester: Noami

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Dashboard extends JFrame {

        private JLabel pointsValueLabel;
        private JLabel starsValueLabel;
        private JLabel lessonsValueLabel;
        private JLabel quizScoreLabel;
        private JLabel progressTextLabel;
        private JLabel levelValueLabel;
        private JProgressBar progressBar;
        private User currentUser;
        private UserStorage userStorage;
        private final Color PINK = Color.decode("#FB699F");
        private final Color SOFT_PINK = Color.decode("#FE9FC6");
        private final Color BLUSH = Color.decode("#FFE8F0");
        private final Color GREEN = Color.decode("#4ADD82");
        private final Color WHITE = Color.WHITE;
        private final Color DARK = Color.decode("#333333");
        private final Color GREY = Color.decode("#888888");
        // Gamification and quiz
        private final Gamification gamification;
        private final ScoreStorage scoreStorage = new FileScoreStorage("scores.txt");
        private LeaderboardPanel leaderboard;
        private JPanel achievementsPanel;
        private JLabel achievementCountLabel;
        private static final int TOTAL_LESSONS = 10;

        // Constructor
        public Dashboard(User user, UserStorage storage) {

                if (user == null || storage == null) {
                        throw new IllegalArgumentException(
                                        "User and UserStorage cannot be null.");
                }

                this.currentUser = user;
                this.userStorage = storage;
                // Load progress belonging to the logged-in user
                this.gamification = new Gamification(
                                currentUser.getUsername());
                setTitle("Java Learning Application - Dashboard");
                setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                setLayout(new BorderLayout());
                AppConfig.applyWindowSettings(this);
                add(createHeader(), BorderLayout.NORTH);
                JScrollPane scroll = new JScrollPane(createMainContent());
                scroll.setBorder(null);
                scroll.setHorizontalScrollBarPolicy(
                                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
                scroll.setVerticalScrollBarPolicy(
                                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
                scroll.getViewport().setScrollMode(JViewport.SIMPLE_SCROLL_MODE);
                scroll.getVerticalScrollBar().setUnitIncrement(16);
                add(scroll, BorderLayout.CENTER);
                add(createBottomNavigation(), BorderLayout.SOUTH);
                refreshDashboard();
        }

        private JPanel createHeader() {

                JPanel header = new JPanel();
                header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
                header.setBackground(PINK);
                header.setBorder(BorderFactory.createEmptyBorder(
                                18, 18, 18, 18));
                JLabel logo = new JLabel("JAVA LEARNING");
                logo.setFont(new Font("Arial", Font.BOLD, 12));
                logo.setForeground(WHITE);
                String username = currentUser.getUsername()
                                .replace("&", "&amp;")
                                .replace("<", "&lt;")
                                .replace(">", "&gt;");
                JLabel welcomeLabel = new JLabel(
                                "Welcome, " + username + "!");
                welcomeLabel.setFont(new Font("Arial", Font.BOLD, 22));
                welcomeLabel.setForeground(WHITE);
                welcomeLabel.getAccessibleContext()
                                .setAccessibleName("Welcome message");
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

                JPanel main = new JPanel(new BorderLayout());
                main.setBackground(BLUSH);
                JPanel content = new JPanel();
                content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
                content.setBackground(BLUSH);
                content.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
                JPanel overviewHeader = new JPanel(new BorderLayout(12, 0));
                overviewHeader.setOpaque(false);
                overviewHeader.setAlignmentX(Component.LEFT_ALIGNMENT);
                overviewHeader.setMaximumSize(new Dimension(Integer.MAX_VALUE, 58));
                JPanel accentBar = new JPanel();
                accentBar.setBackground(PINK);
                accentBar.setPreferredSize(new Dimension(5, 45));
                JPanel headingContent = new JPanel();
                headingContent.setLayout(new BoxLayout(headingContent, BoxLayout.Y_AXIS));
                headingContent.setOpaque(false);
                JLabel overviewTitle = new JLabel("Learning Overview");
                overviewTitle.setFont(new Font("Arial", Font.BOLD, 20));
                overviewTitle.setForeground(DARK);
                JLabel overviewSubtitle = new JLabel("Track your learning progress.");
                overviewSubtitle.setFont(new Font("Arial", Font.PLAIN, 11));
                overviewSubtitle.setForeground(GREY);
                headingContent.add(overviewTitle);
                headingContent.add(Box.createVerticalStrut(4));
                headingContent.add(overviewSubtitle);
                overviewHeader.add(accentBar, BorderLayout.WEST);
                overviewHeader.add(headingContent, BorderLayout.CENTER);
                content.add(overviewHeader);
                content.add(Box.createVerticalStrut(18));
                // Four summary cards.
                JPanel cards = new JPanel(new GridLayout(2, 2, 10, 10));
                cards.setBackground(BLUSH);
                cards.setAlignmentX(Component.LEFT_ALIGNMENT);
                cards.setPreferredSize(new Dimension(300, 175));
                cards.setMaximumSize(new Dimension(Integer.MAX_VALUE, 175));
                cards.add(createCard("Lessons", "0 / " + TOTAL_LESSONS, PINK));
                cards.add(createCard("Quiz Score", latestQuizScore(), GREEN));
                cards.add(createCard("Total Points", "0", SOFT_PINK));
                cards.add(createCard("Total Stars", "0", GREEN));
                content.add(cards);
                content.add(Box.createVerticalStrut(10));
                // Fullwidth player level card.
                JPanel levelCard = createCard(
                                "Player Level",
                                gamification.getLevel() + " - " + gamification.getLevelTitle(),
                                PINK);
                levelCard.setAlignmentX(Component.LEFT_ALIGNMENT);
                levelCard.setPreferredSize(new Dimension(300, 75));
                levelCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 75));
                content.add(levelCard);
                content.add(Box.createVerticalStrut(12));
                JPanel progressPanel = new JPanel();
                progressPanel.setLayout(new BoxLayout(progressPanel, BoxLayout.Y_AXIS));
                progressPanel.setBackground(WHITE);
                progressPanel.setBorder(BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(SOFT_PINK, 1),
                                BorderFactory.createEmptyBorder(15, 15, 15, 15)));
                progressPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
                progressPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 180));
                JLabel progressTitle = new JLabel("Learning Progress");
                progressTitle.setFont(new Font("Arial", Font.BOLD, 15));
                progressTitle.setForeground(DARK);
                progressTextLabel = new JLabel("Overall Completion: 0%");
                progressTextLabel.setFont(new Font("Arial", Font.PLAIN, 12));
                progressTextLabel.setForeground(GREY);
                progressBar = new JProgressBar(0, 100);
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
                progressPanel.add(progressTextLabel);
                progressPanel.add(Box.createVerticalStrut(8));
                progressPanel.add(progressBar);
                progressPanel.add(Box.createVerticalStrut(15));
                progressPanel.add(continueButton);
                content.add(progressPanel);
                content.add(Box.createVerticalStrut(18));
                achievementsPanel = createAchievementsPanel();
                achievementsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
                content.add(achievementsPanel);
                content.add(Box.createVerticalStrut(18));
                leaderboard = new LeaderboardPanel(scoreStorage);
                leaderboard.setAlignmentX(Component.LEFT_ALIGNMENT);
                content.add(leaderboard);
                main.add(content, BorderLayout.CENTER);
                return main;
        }

        // create achievement and badge section
        private JPanel createAchievementsPanel() {

                JPanel panel = new JPanel();
                panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
                panel.setBackground(WHITE);
                panel.setBorder(BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(SOFT_PINK, 1),
                                BorderFactory.createEmptyBorder(15, 12, 15, 12)));
                panel.setAlignmentX(Component.LEFT_ALIGNMENT);
                // Section heading
                JPanel heading = new JPanel(new BorderLayout());
                heading.setOpaque(false);
                heading.setAlignmentX(Component.LEFT_ALIGNMENT);
                JLabel title = new JLabel("My Achievements");
                title.setFont(new Font("Arial", Font.BOLD, 15));
                title.setForeground(DARK);
                achievementCountLabel = new JLabel("0 / 5 Unlocked");
                achievementCountLabel.setFont(
                                new Font("Arial", Font.BOLD, 11));
                achievementCountLabel.setForeground(PINK);
                heading.add(title, BorderLayout.WEST);
                heading.add(achievementCountLabel, BorderLayout.EAST);
                panel.add(heading);
                panel.add(Box.createVerticalStrut(15));
                String[][] badges = {
                                { "First Step", "Complete your first lesson" },
                                { "Bookworm", "Complete 5 lessons" },
                                { "Java Explorer", "Complete 10 lessons" },
                                { "Quiz Master", "Score at least 80%" },
                                { "Perfect Star", "Score 100% in a quiz" }
                };

                String[] icons = { "🌱", "📚", "🏆", "⭐", "💎" };
                java.util.List<String> unlocked = gamification.getUnlockedBadges();
                int unlockedCount = 0;
                JPanel badgeGrid = new JPanel(new GridLayout(0, 2, 8, 8));
                badgeGrid.setBackground(WHITE);
                badgeGrid.setAlignmentX(Component.LEFT_ALIGNMENT);

                for (int i = 0; i < badges.length; i++) {

                        boolean isUnlocked = unlocked.contains(badges[i][0]);
                        if (isUnlocked) {
                                unlockedCount++;
                        }

                        JPanel badgeCard = new JPanel();
                        badgeCard.setLayout(
                                        new BoxLayout(badgeCard, BoxLayout.Y_AXIS));
                        badgeCard.setBackground(
                                        isUnlocked ? BLUSH : new Color(245, 245, 245));
                        badgeCard.setBorder(BorderFactory.createCompoundBorder(
                                        BorderFactory.createLineBorder(
                                                        isUnlocked ? SOFT_PINK : Color.LIGHT_GRAY),
                                        BorderFactory.createEmptyBorder(10, 5, 10, 5)));
                        JLabel iconLabel = new JLabel(icons[i]);
                        iconLabel.setFont(
                                        new Font("Segoe UI Emoji", Font.PLAIN, 25));
                        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                        JLabel nameLabel = new JLabel(badges[i][0]);
                        nameLabel.setFont(new Font("Arial", Font.BOLD, 11));
                        nameLabel.setForeground(DARK);
                        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                        JLabel descriptionLabel = new JLabel(
                                        "<html><center>" + badges[i][1] + "</center></html>");
                        descriptionLabel.setFont(new Font("Arial", Font.PLAIN, 9));
                        descriptionLabel.setForeground(GREY);
                        descriptionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                        JLabel statusLabel = new JLabel(
                                        isUnlocked ? "UNLOCKED" : "LOCKED");
                        statusLabel.setFont(new Font("Arial", Font.BOLD, 9));
                        statusLabel.setForeground(
                                        isUnlocked ? GREEN.darker() : GREY);
                        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                        badgeCard.add(iconLabel);
                        badgeCard.add(Box.createVerticalStrut(5));
                        badgeCard.add(nameLabel);
                        badgeCard.add(Box.createVerticalStrut(3));
                        badgeCard.add(descriptionLabel);
                        badgeCard.add(Box.createVerticalStrut(6));
                        badgeCard.add(statusLabel);
                        badgeGrid.add(badgeCard);
                }

                JPanel placeholder = new JPanel();
                placeholder.setOpaque(false);
                badgeGrid.add(placeholder);
                achievementCountLabel.setText(
                                unlockedCount + " / " + badges.length + " Unlocked");
                badgeGrid.setPreferredSize(new Dimension(270, 390));
                badgeGrid.setMaximumSize(
                                new Dimension(Integer.MAX_VALUE, 390));
                panel.add(badgeGrid);
                panel.setPreferredSize(new Dimension(300, 445));
                panel.setMaximumSize(
                                new Dimension(Integer.MAX_VALUE, 445));
                return panel;
        }

        // Refresh achievement status after lessons or quizzes
        private void refreshAchievementsDisplay() {

                if (achievementsPanel == null
                                || achievementsPanel.getParent() == null) {
                        return;
                }
                Container parent = achievementsPanel.getParent();
                int position = -1;

                for (int i = 0; i < parent.getComponentCount(); i++) {
                        if (parent.getComponent(i) == achievementsPanel) {
                                position = i;
                                break;
                        }
                }

                if (position == -1) {
                        return;
                }

                parent.remove(achievementsPanel);
                achievementsPanel = createAchievementsPanel();
                parent.add(achievementsPanel, position);
                parent.revalidate();
                parent.repaint();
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

                if ("Total Points".equals(title)) {
                        pointsValueLabel = valueLabel;
                } else if ("Total Stars".equals(title)) {
                        starsValueLabel = valueLabel;
                } else if ("Lessons".equals(title)) {
                        lessonsValueLabel = valueLabel;
                } else if ("Quiz Score".equals(title)) {
                        quizScoreLabel = valueLabel;
                } else if ("Player Level".equals(title)) {
                        levelValueLabel = valueLabel;
                        levelValueLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
                }
                card.add(titleLabel);
                card.add(Box.createVerticalStrut(12));
                card.add(valueLabel);
                return card;
        }

        private void styleMainButton(JButton button) {

                button.setFont(new Font("Arial", Font.BOLD, 12));
                button.setForeground(WHITE);
                button.setBackground(PINK);
                button.setFocusPainted(false);
                button.setBorderPainted(false);
                button.setContentAreaFilled(true);
                button.setOpaque(true);
                button.setBorder(BorderFactory.createEmptyBorder(
                                10, 18, 10, 18));
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
                button.setAlignmentX(Component.LEFT_ALIGNMENT);
                button.getAccessibleContext()
                                .setAccessibleDescription("Main application action button");
        }

        // Bottom navigation
        private JPanel createBottomNavigation() {

                JPanel navigation = new JPanel(new GridLayout(1, 4, 0, 0));
                navigation.setBackground(WHITE);
                navigation.setBorder(BorderFactory.createCompoundBorder(
                                BorderFactory.createMatteBorder(
                                                1, 0, 0, 0, SOFT_PINK),
                                BorderFactory.createEmptyBorder(8, 3, 8, 3)));
                JButton dashboardButton = createNavButton("⌂", "Home");
                JButton learningButton = createNavButton("▤", "Learn");
                JButton quizButton = createNavButton("✎", "Quiz");
                JButton logoutButton = createNavButton("↪", "Logout");
                dashboardButton.setForeground(PINK);
                dashboardButton.setEnabled(false);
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
                // Accessibility support
                button.setToolTipText(text);
                button.getAccessibleContext().setAccessibleName(text);
                JLabel iconLabel = new JLabel(icon);
                iconLabel.setFont(
                                new Font("Segoe UI Symbol", Font.PLAIN, 20));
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

        private void refreshGamificationDisplay() {

                pointsValueLabel.setText(
                                String.valueOf(gamification.getTotalPoints()));
                int totalStars = gamification.getTotalStars();
                starsValueLabel.setText("★ " + totalStars);
                starsValueLabel.setFont(
                                new Font("Segoe UI Symbol", Font.BOLD, 21));
                int completed = Math.min(
                                gamification.getCompletedLessons(),
                                TOTAL_LESSONS);
                int percentage = (completed * 100) / TOTAL_LESSONS;
                lessonsValueLabel.setText(
                                completed + " / " + TOTAL_LESSONS);
                progressTextLabel.setText(
                                "Overall Completion: " + percentage + "%");
                progressBar.setValue(percentage);
                progressBar.setString(percentage + "%");
                levelValueLabel.setText(
                                gamification.getLevel()
                                                + " - " + gamification.getLevelTitle());
        }

        // Refresh all dashboard information
        private void refreshDashboard() {

                refreshGamificationDisplay();
                quizScoreLabel.setText(latestQuizScore());
                refreshAchievementsDisplay();
                if (leaderboard != null) {
                        leaderboard.refresh();
                }
        }

        private void openLearning() {

                LearningModule learning = new LearningModule(gamification);
                learning.addWindowListener(new WindowAdapter() {

                        @Override
                        public void windowClosed(WindowEvent e) {
                                refreshDashboard();
                        }
                });
                learning.setVisible(true);
        }

        private void openQuiz() {

                QuizManager manager = new QuizManager(
                                QuestionBank.getQuestions(), scoreStorage);
                JDialog dialog = new JDialog(this, "Quiz", true);
                dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
                dialog.setContentPane(
                                new QuizPanel(
                                                manager,
                                                scoreStorage,
                                                currentUser.getUsername(),
                                                gamification));

                AppConfig.applyDialogSettings(dialog);
                dialog.setVisible(true);
                refreshDashboard();
        }

        private String latestQuizScore() {

                try {
                        java.util.List<QuizResult> mine = scoreStorage.getResultsForUser(
                                        currentUser.getUsername());

                        if (!mine.isEmpty()) {
                                QuizResult latest = mine.get(mine.size() - 1);
                                return Math.round(latest.getPercentage()) + "%";
                        }

                } catch (java.io.IOException e) {
                        System.out.println(
                                        "Unable to retrieve quiz scores: "
                                                        + e.getMessage());
                }
                return "0%";
        }
        public static void main(String[] args) {

                SwingUtilities.invokeLater(() -> {
                        new Login().setVisible(true);
                });
        }
}
