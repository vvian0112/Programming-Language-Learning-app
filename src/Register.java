
// Creator: Vivian Ostavia (101298)
// This class handles new user registration.

import javax.swing.*;
import java.awt.*;

public class Register extends JFrame {

    private JTextField usernameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    private UserStorage userStorage;

    // Matching Login colour palette
    private final Color PINK = Color.decode("#FB699F");
    private final Color SOFT_PINK = Color.decode("#FE9FC6");
    private final Color BLUSH = Color.decode("#FFE8F0");
    private final Color WHITE = Color.WHITE;
    private final Color DARK = Color.decode("#333333");
    private final Color GREY = Color.decode("#888888");

    public Register() {

        userStorage = new UserStorage();

        setTitle("Java Learning Application - Register");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        AppConfig.applyWindowSettings(this);

        // Main background
        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(BLUSH);

        // Registration card
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(
                18, 22, 18, 22));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(4, 0, 4, 0);

        // Application name
        JLabel appName = new JLabel(
                "JAVA LEARNING",
                SwingConstants.CENTER);
        appName.setFont(new Font("Arial", Font.BOLD, 11));
        appName.setForeground(SOFT_PINK);

        gbc.gridy = 0;
        panel.add(appName, gbc);

        // Title
        JLabel title = new JLabel(
                "Create Account",
                SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(PINK);

        gbc.gridy++;
        gbc.insets = new Insets(8, 0, 4, 0);
        panel.add(title, gbc);

        // Subtitle
        JLabel subtitle = new JLabel(
                "Start your Java learning journey!",
                SwingConstants.CENTER);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 11));
        subtitle.setForeground(GREY);

        gbc.gridy++;
        gbc.insets = new Insets(3, 0, 12, 0);
        panel.add(subtitle, gbc);

        // Username
        gbc.gridy++;
        gbc.insets = new Insets(4, 0, 4, 0);
        panel.add(createLabel("Username"), gbc);

        usernameField = new JTextField();
        styleTextField(usernameField);

        gbc.gridy++;
        panel.add(usernameField, gbc);

        // Email
        gbc.gridy++;
        gbc.insets = new Insets(7, 0, 4, 0);
        panel.add(createLabel("Email Address"), gbc);

        emailField = new JTextField();
        styleTextField(emailField);

        gbc.gridy++;
        gbc.insets = new Insets(4, 0, 4, 0);
        panel.add(emailField, gbc);

        // Password
        gbc.gridy++;
        gbc.insets = new Insets(7, 0, 4, 0);
        panel.add(createLabel("Password"), gbc);

        passwordField = new JPasswordField();
        styleTextField(passwordField);

        gbc.gridy++;
        gbc.insets = new Insets(4, 0, 4, 0);
        panel.add(passwordField, gbc);

        // Confirm password
        gbc.gridy++;
        gbc.insets = new Insets(7, 0, 4, 0);
        panel.add(createLabel("Confirm Password"), gbc);

        confirmPasswordField = new JPasswordField();
        styleTextField(confirmPasswordField);

        gbc.gridy++;
        gbc.insets = new Insets(4, 0, 4, 0);
        panel.add(confirmPasswordField, gbc);

        // Register button
        JButton registerButton = new JButton("Create Account");
        styleButton(registerButton, PINK);

        gbc.gridy++;
        gbc.insets = new Insets(14, 0, 6, 0);
        panel.add(registerButton, gbc);

        // Back to login button
        JButton loginButton = new JButton("Back to Login");
        styleButton(loginButton, SOFT_PINK);

        gbc.gridy++;
        gbc.insets = new Insets(4, 0, 4, 0);
        panel.add(loginButton, gbc);

        // Button actions
        registerButton.addActionListener(e -> registerAccount());

        loginButton.addActionListener(e -> {
            dispose();
            new Login().setVisible(true);
        });

        background.add(panel);
        add(background);

        getRootPane().setDefaultButton(registerButton);
    }

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(DARK);

        return label;
    }

    private void styleTextField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 12));
        field.setPreferredSize(new Dimension(270, 34));
        field.setBackground(WHITE);
        field.setForeground(DARK);
        field.setCaretColor(PINK);

        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(SOFT_PINK, 1),
                BorderFactory.createEmptyBorder(4, 9, 4, 9)));
    }

    private void styleButton(JButton button, Color color) {

        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBackground(color);
        button.setForeground(WHITE);
        button.setPreferredSize(new Dimension(270, 36));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void registerAccount() {

        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();

        String password = new String(passwordField.getPassword());

        String confirmPassword = new String(confirmPasswordField.getPassword());

        // Check empty fields
        if (username.isEmpty() || email.isEmpty()
                || password.isEmpty() || confirmPassword.isEmpty()) {

            AppMessage.show(
                    this,
                    "Please fill in all fields.",
                    "Registration Required");
            return;
        }

        // Check email format
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            AppMessage.show(
                    this,
                    "Please enter a valid email address.",
                    "Invalid Email");
            return;
        }

        // Check password confirmation
        if (!password.equals(confirmPassword)) {

            AppMessage.show(
                    this,
                    "Passwords do not match.",
                    "Registration Error");
            return;
        }

        // Hash password
        String passwordHash = UserStorage.hashPassword(password);

        User user = new User(username, email, passwordHash);

        // Save account
        if (userStorage.register(user)) {

            AppMessage.show(
                    this,
                    "Account created successfully!",
                    "Registration Successful");

            dispose();
            new Login().setVisible(true);

        } else {

            AppMessage.show(
                    this,
                    "Username already exists or account could not be saved.",
                    "Registration Failed");
        }
    }

}
