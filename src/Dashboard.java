
import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    private JLabel pointsValueLabel;
    private JLabel starsValueLabel;

    // Colour palette
    private final Color PINK = Color.decode("#FB699F");
    private final Color SOFT_PINK = Color.decode("#FE9FC6");
    private final Color BLUSH = Color.decode("#FFE8F0");
    private final Color GREEN = Color.decode("#4ADD82");
    private final Color WHITE = Color.decode("#FFFFFF");
    private final Color DARK = Color.decode("#333333");
    // Member 3: Gamification Module
    private final Gamification gamification = new Gamification();

    public Dashboard() {

        // Main window
        setTitle("Java Learning App");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Add sidebar and dashboard content
        add(createSidebar(), BorderLayout.WEST);
        add(createMainContent(), BorderLayout.CENTER);
        refreshGamificationDisplay();
    }

    // Sidebar navigation
    private JPanel createSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setBackground(PINK);
        sidebar.setPreferredSize(new Dimension(210, 650));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(25, 15, 20, 15));

        JLabel logo = new JLabel("Java Learning");
        logo.setFont(new Font("Arial", Font.BOLD, 22));
        logo.setForeground(WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(45));

        String[] menuItems = {
                "Dashboard",
                "Learning",
                "Quiz",
                "Rewards",
                "My Progress"
        };

        for (String item : menuItems) {
            JButton button = new JButton(item);

            button.setFont(new Font("Arial", Font.BOLD, 14));
            button.setForeground(WHITE);
            button.setBackground(PINK);
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setHorizontalAlignment(SwingConstants.LEFT);
            button.setMaximumSize(new Dimension(180, 45));
            button.setAlignmentX(Component.LEFT_ALIGNMENT);

            if (item.equals("Quiz")) {
                button.addActionListener(e -> openQuiz()); // Member 2: opens the Quiz Module
            }

            sidebar.add(button);
            sidebar.add(Box.createVerticalStrut(10));
        }

        return sidebar;
    }

    // Main dashboard content
    private JPanel createMainContent() {

        JPanel main = new JPanel(new BorderLayout(20, 20));
        main.setBackground(BLUSH);
        main.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel welcome = new JLabel("Welcome, Learner!");
        welcome.setFont(new Font("Arial", Font.BOLD, 27));
        welcome.setForeground(DARK);

        JLabel subtitle = new JLabel("Ready to continue your Java journey?");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(DARK);

        JPanel heading = new JPanel();
        heading.setOpaque(false);
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.add(welcome);
        heading.add(Box.createVerticalStrut(8));
        heading.add(subtitle);

        header.add(heading, BorderLayout.WEST);

        main.add(header, BorderLayout.NORTH);

        // Summary cards
        JPanel cards = new JPanel(new GridLayout(1, 4, 15, 15));
        cards.setOpaque(false);

        cards.add(createCard("Lessons Completed", "0 / 10", PINK));
        cards.add(createCard("Quiz Score", "0%", GREEN));
        cards.add(createCard("Total Points", "0 ★", SOFT_PINK));
        cards.add(createCard("Total Stars", "0 ★", GREEN));

        // Learning progress
        JPanel progressPanel = new JPanel();
        progressPanel.setBackground(WHITE);
        progressPanel.setLayout(new BoxLayout(progressPanel, BoxLayout.Y_AXIS));
        progressPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel progressTitle = new JLabel("Your Learning Progress");
        progressTitle.setFont(new Font("Arial", Font.BOLD, 19));

        JLabel progressText = new JLabel("Overall Completion: 0%");
        progressText.setFont(new Font("Arial", Font.PLAIN, 14));

        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setValue(0);
        progressBar.setStringPainted(true);
        progressBar.setForeground(GREEN);
        progressBar.setBackground(BLUSH);
        progressBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 20));

        JButton continueButton = new JButton("Continue Learning");
        continueButton.setBackground(PINK);
        continueButton.setForeground(WHITE);
        continueButton.setFocusPainted(false);
        continueButton.setFont(new Font("Arial", Font.BOLD, 14));
        continueButton.setBorder(
                BorderFactory.createEmptyBorder(12, 20, 12, 20));

        progressPanel.add(progressTitle);
        progressPanel.add(Box.createVerticalStrut(20));
        progressPanel.add(progressText);
        progressPanel.add(Box.createVerticalStrut(12));
        progressPanel.add(progressBar);
        progressPanel.add(Box.createVerticalStrut(25));
        progressPanel.add(continueButton);

        // Center content
        JPanel center = new JPanel(new BorderLayout(15, 20));
        center.setOpaque(false);
        center.add(cards, BorderLayout.NORTH);
        center.add(progressPanel, BorderLayout.CENTER);

        main.add(center, BorderLayout.CENTER);

        return main;
    }

    // Reusable dashboard card
    private JPanel createCard(String title, String value, Color accent) {

        JPanel card = new JPanel();
        card.setBackground(WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 5, 0, 0, accent),
                        BorderFactory.createEmptyBorder(20, 15, 20, 15)));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        titleLabel.setForeground(DARK);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI Symbol", Font.BOLD, 25));
        valueLabel.setForeground(accent);

        // Store the Total Points label for later updates
        // Store Gamification labels for later updates
        if (title.equals("Total Points")) {
            pointsValueLabel = valueLabel;
        }

        if (title.equals("Total Stars")) {
            starsValueLabel = valueLabel;
        }

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(15));
        card.add(valueLabel);

        return card;
    }

    private void refreshGamificationDisplay() {
        pointsValueLabel.setText(gamification.getTotalPoints() + " ★");
        starsValueLabel.setText(gamification.getTotalStars() + " ★");
    }

    // Open the Quiz Module (Member 2) in its own phone-sized window
    private void openQuiz() {
        ScoreStorage storage = new FileScoreStorage("scores.txt");
        QuizManager manager = new QuizManager(QuestionBank.getQuestions(), storage);
        JDialog dialog = new JDialog(this, "Quiz", true);
        dialog.setContentPane(new QuizPanel(manager, storage, gamification));
        dialog.pack();
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
        refreshGamificationDisplay();
    }

    // Run application
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            Dashboard dashboard = new Dashboard();
            dashboard.setVisible(true);
        });
    }
}
