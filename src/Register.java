
// Programming Language Learning App - Registration Module (TMF 2954 Project)
// Creator: Vivian Ostavia (101298)
// Purpose: Allows new users to create accounts by entering their username,
// email address, and password.
// Tester: Noami

import javax.swing.*;
import java.awt.*;

public class Register extends JFrame {

        private JTextField usernameField;
        private JTextField emailField;
        private JPasswordField passwordField;
        private JPasswordField confirmPasswordField;

        private UserStorage userStorage;

        // Application colour constants
        private static final Color PINK = Color.decode("#FB699F");
        private static final Color SOFT_PINK = Color.decode("#FE9FC6");
        private static final Color BLUSH = Color.decode("#FFE8F0");
        private static final Color WHITE = Color.WHITE;
        private static final Color DARK = Color.decode("#333333");
        private static final Color GREY = Color.decode("#888888");

        public Register() {

                userStorage = new UserStorage();

                setTitle("Java Learning Application - Register");
                setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

                AppConfig.applyWindowSettings(this);

                JPanel background = new JPanel(new GridBagLayout());
                background.setBackground(BLUSH);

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

                // Main title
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
                usernameField.setToolTipText("Enter your username");
                usernameField.getAccessibleContext()
                                .setAccessibleName("Username");

                gbc.gridy++;
                panel.add(usernameField, gbc);

                // Email
                gbc.gridy++;
                gbc.insets = new Insets(7, 0, 4, 0);
                panel.add(createLabel("Email Address"), gbc);

                emailField = new JTextField();
                styleTextField(emailField);
                emailField.setToolTipText("Enter your email address");
                emailField.getAccessibleContext()
                                .setAccessibleName("Email address");

                gbc.gridy++;
                gbc.insets = new Insets(4, 0, 4, 0);
                panel.add(emailField, gbc);

                // Password
                gbc.gridy++;
                gbc.insets = new Insets(7, 0, 4, 0);
                panel.add(createLabel("Password"), gbc);

                passwordField = new JPasswordField();
                styleTextField(passwordField);
                passwordField.setToolTipText("Create your password");
                passwordField.getAccessibleContext()
                                .setAccessibleName("Password");

                gbc.gridy++;
                gbc.insets = new Insets(4, 0, 4, 0);
                panel.add(passwordField, gbc);

                // Confirm password
                gbc.gridy++;
                gbc.insets = new Insets(7, 0, 4, 0);
                panel.add(createLabel("Confirm Password"), gbc);

                confirmPasswordField = new JPasswordField();
                styleTextField(confirmPasswordField);
                confirmPasswordField.setToolTipText(
                                "Re-enter your password");
                confirmPasswordField.getAccessibleContext()
                                .setAccessibleName("Confirm password");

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

        // Create reusable form labels
        private JLabel createLabel(String text) {

                JLabel label = new JLabel(text);
                label.setFont(new Font("Arial", Font.BOLD, 12));
                label.setForeground(DARK);

                return label;
        }

        // Apply consistent text field styling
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

        // Apply consistent button styling
        private void styleButton(JButton button, Color color) {

                button.setFont(new Font("Arial", Font.BOLD, 12));
                button.setBackground(color);
                button.setForeground(WHITE);
                button.setPreferredSize(new Dimension(270, 36));
                button.setFocusPainted(false);
                button.setBorderPainted(false);
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        // Clear password input fields
        private void clearPasswordFields() {
                passwordField.setText("");
                confirmPasswordField.setText("");
        }

        // Validate and register a new account

        private void registerAccount() {

                String username = usernameField.getText().trim();
                String email = emailField.getText().trim();

                char[] password = passwordField.getPassword();
                char[] confirmPassword = confirmPasswordField.getPassword();

                try {

                        // 1. Validate required fields
                        if (username.isEmpty()
                                        || email.isEmpty()
                                        || password.length == 0
                                        || confirmPassword.length == 0) {

                                AppMessage.show(
                                                this,
                                                "Please fill in all required fields.",
                                                "Registration Required");
                                return;
                        }

                        // 2. Validate username for CSV storage
                        if (username.contains(",")
                                        || username.contains("\n")
                                        || username.contains("\r")) {

                                AppMessage.show(
                                                this,
                                                "Username cannot contain commas or line breaks.",
                                                "Invalid Username");
                                return;
                        }

                        // 3. Validate email format (must end with .com)
                        String emailRegex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.com$";

                        if (!email.matches(emailRegex)) {

                                AppMessage.show(
                                                this,
                                                "Please enter a valid email address ending with .com.",
                                                "Invalid Email");
                                return;
                        }

                        // 4. Check password confirmation
                        if (!java.util.Arrays.equals(password, confirmPassword)) {

                                AppMessage.show(
                                                this,
                                                "Passwords do not match. Please try again.",
                                                "Password Mismatch");

                                clearPasswordFields();
                                return;
                        }

                        // 5. Hash password
                        String passwordHash = UserStorage.hashPassword(
                                        new String(password));

                        // 6. Create user account
                        User newUser = new User(
                                        username,
                                        email,
                                        passwordHash);

                        boolean registered = userStorage.register(newUser);

                        // 7. Display registration result
                        if (registered) {

                                AppMessage.show(
                                                this,
                                                "Your account has been created successfully!",
                                                "Registration Successful");

                                dispose();
                                new Login().setVisible(true);

                        } else {

                                AppMessage.show(
                                                this,
                                                "Username already exists or registration failed.",
                                                "Registration Failed");

                                clearPasswordFields();
                        }

                } finally {

                        // Clear password arrays from memory
                        java.util.Arrays.fill(password, '\0');
                        java.util.Arrays.fill(confirmPassword, '\0');
                }
        }

}
