
// Programming Language Learning App - Logout Module (TMF 2954 Project)
// Creator: Vivian Ostavia (101298
// Purpose: Provides a logout confirmation interface and allows users
// to safely end their current session.
// Tester: Noami

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public final class Logout {

        private static final Color PINK = Color.decode("#FB699F");
        private static final Color SOFT_PINK = Color.decode("#FE9FC6");
        private static final Color DARK = Color.decode("#333333");
        private static final Color WHITE = Color.WHITE;

        private Logout() {
                throw new UnsupportedOperationException(
                                "Logout is a utility class.");
        }

        public static void logout(
                        JFrame currentWindow,
                        UserStorage userStorage) {

                if (currentWindow == null || userStorage == null) {
                        throw new IllegalArgumentException(
                                        "Window and UserStorage cannot be null.");
                }

                JDialog dialog = new JDialog(
                                currentWindow, "Confirm Logout", true);
                dialog.setUndecorated(true);
                dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
                dialog.setSize(290, 165);
                dialog.setLocationRelativeTo(currentWindow);
                JPanel main = new JPanel(new BorderLayout(10, 12));
                main.setBackground(WHITE);
                main.setBorder(BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(SOFT_PINK, 1),
                                new EmptyBorder(15, 15, 12, 15)));
                JLabel heading = new JLabel(
                                "Confirm Logout",
                                SwingConstants.CENTER);
                heading.setFont(new Font("Arial", Font.BOLD, 16));
                heading.setForeground(PINK);
                JTextArea message = new JTextArea(
                                "Are you sure you want to log out?");

                message.setFont(new Font("Arial", Font.PLAIN, 12));
                message.setForeground(DARK);
                message.setBackground(WHITE);
                message.setLineWrap(true);
                message.setWrapStyleWord(true);
                message.setEditable(false);
                message.setFocusable(false);
                message.setOpaque(false);
                message.setHighlighter(null);
                JPanel messagePanel = new JPanel(new GridBagLayout());
                messagePanel.setBackground(WHITE);
                messagePanel.add(message);
                JButton yesButton = new JButton("Yes");
                JButton noButton = new JButton("No");
                styleButton(yesButton);
                styleButton(noButton);
                JPanel buttonPanel = new JPanel();
                buttonPanel.setBackground(WHITE);
                buttonPanel.add(yesButton);
                buttonPanel.add(noButton);
                main.add(heading, BorderLayout.NORTH);
                main.add(messagePanel, BorderLayout.CENTER);
                main.add(buttonPanel, BorderLayout.SOUTH);
                yesButton.addActionListener(e -> {
                        userStorage.logout();
                        dialog.dispose();
                        currentWindow.dispose();
                        new Login().setVisible(true);
                });

                noButton.addActionListener(e -> dialog.dispose());
                dialog.setContentPane(main);
                dialog.getRootPane().setDefaultButton(noButton);
                dialog.setLocationRelativeTo(currentWindow);
                dialog.setVisible(true);
        }

        // Apply consistent confirmation button styling
        private static void styleButton(JButton button) {

                button.setFont(new Font("Arial", Font.BOLD, 12));
                button.setForeground(WHITE);
                button.setBackground(PINK);
                button.setPreferredSize(new Dimension(75, 30));
                button.setFocusPainted(false);
                button.setBorderPainted(false);
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }
}
