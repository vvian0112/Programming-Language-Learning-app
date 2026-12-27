
// Programming Language Learning App - Login Module (TMF 2954 Project)
// Creator: Vivian Ostavia (101298)
// Purpose: Provides the login interface and validates user credentials
// to allow registered users to access the application.
// Tester: Noami

import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private UserStorage userStorage;
    private static final Color PINK = Color.decode("#FB699F");
    private static final Color SOFT_PINK = Color.decode("#FE9FC6");
    private static final Color BLUSH = Color.decode("#FFE8F0");
    private static final Color WHITE = Color.WHITE;
    private static final Color DARK = Color.decode("#333333");
    private static final Color GREY = Color.decode("#888888");

    public Login() {

        userStorage = new UserStorage();

        setTitle("Java Learning Application - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        AppConfig.applyWindowSettings(this);
        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(BLUSH);
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(
                25, 22, 25, 22));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 0, 5, 0);
        JLabel appName = new JLabel(
                "JAVA LEARNING",
                SwingConstants.CENTER);
        appName.setFont(new Font("Arial", Font.BOLD, 12));
        appName.setForeground(SOFT_PINK);
        gbc.gridy = 0;
        panel.add(appName, gbc);
        // Main title
        JLabel title = new JLabel(
                "Welcome Back!",
                SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(PINK);
        gbc.gridy++;
        gbc.insets = new Insets(12, 0, 5, 0);
        panel.add(title, gbc);
        // Subtitle
        JLabel subtitle = new JLabel(
                "Login to continue learning Java",
                SwingConstants.CENTER);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setForeground(GREY);
        gbc.gridy++;
        gbc.insets = new Insets(3, 0, 20, 0);
        panel.add(subtitle, gbc);
        // Username label
        gbc.gridy++;
        gbc.insets = new Insets(5, 0, 5, 0);
        panel.add(createLabel("Username"), gbc);
        // Username field
        usernameField = new JTextField();
        styleTextField(usernameField);
        usernameField.setToolTipText("Enter your username");
        usernameField.getAccessibleContext()
                .setAccessibleName("Username");
        gbc.gridy++;
        panel.add(usernameField, gbc);
        // Password label
        gbc.gridy++;
        gbc.insets = new Insets(12, 0, 5, 0);
        panel.add(createLabel("Password"), gbc);
        // Password field
        passwordField = new JPasswordField();
        styleTextField(passwordField);
        passwordField.setToolTipText("Enter your password");
        passwordField.getAccessibleContext()
                .setAccessibleName("Password");
        gbc.gridy++;
        gbc.insets = new Insets(5, 0, 5, 0);
        panel.add(passwordField, gbc);
        // Login button
        JButton loginButton = new JButton("Login");
        styleButton(loginButton, PINK);
        loginButton.setToolTipText("Log in to your account");
        gbc.gridy++;
        gbc.insets = new Insets(22, 0, 8, 0);
        panel.add(loginButton, gbc);
        // Register button
        JButton registerButton = new JButton("Create Account");
        styleButton(registerButton, SOFT_PINK);
        registerButton.setToolTipText("Create a new account");
        gbc.gridy++;
        gbc.insets = new Insets(5, 0, 5, 0);
        panel.add(registerButton, gbc);
        // Button actions
        loginButton.addActionListener(e -> loginAccount());
        registerButton.addActionListener(e -> {
            new Register().setVisible(true);
            dispose();
        });

        background.add(panel);
        add(background);
        getRootPane().setDefaultButton(loginButton);
    }

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(DARK);
        return label;
    }

    private void styleTextField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 13));
        field.setPreferredSize(new Dimension(270, 38));
        field.setBackground(WHITE);
        field.setForeground(DARK);
        field.setCaretColor(PINK);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(SOFT_PINK, 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
    }

    // Apply consistent button styling
    private void styleButton(JButton button, Color color) {

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBackground(color);
        button.setForeground(WHITE);
        button.setPreferredSize(new Dimension(270, 40));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void loginAccount() {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        if (username.isEmpty() || password.isEmpty()) {

            AppMessage.show(
                    this,
                    "Please enter your username and password.",
                    "Login Required");

            passwordField.setText("");
            return;
        }

        User user = userStorage.login(username, password);
        passwordField.setText("");
        if (user != null) {
            dispose();
            Dashboard dashboard = new Dashboard(user, userStorage);
            dashboard.setVisible(true);
        } else {
            AppMessage.show(
                    this,
                    "Invalid username or password. Please try again.",
                    "Login Failed");
            passwordField.requestFocusInWindow();
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Login().setVisible(true);
        });
    }
}
