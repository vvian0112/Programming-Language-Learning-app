
// Programming Language Learning App - Custom Message Module
// TMF 2954 Project
// Creator: Vivian Ostavia (101298)
// Purpose: Displays customized popup messages for application notifications
// and user feedback.
// Tester: Noami

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public final class AppMessage {

        private static final Color PINK = Color.decode("#FB699F");
        private static final Color SOFT_PINK = Color.decode("#FE9FC6");
        private static final Color DARK = Color.decode("#333333");
        private static final Color WHITE = Color.WHITE;
        private AppMessage() {
                throw new UnsupportedOperationException(
                                "AppMessage is a utility class.");
        }

        // Overloaded method with a default title
        public static void show(JFrame parent, String message) {
                show(parent, message, "Notification");
        }

        // Displays a popup with a custom title
        public static void show(JFrame parent, String message, String title) {

                if (message == null || message.trim().isEmpty()) {
                        message = "No message available.";
                }
                if (title == null || title.trim().isEmpty()) {
                        title = "Notification";
                }
                JDialog dialog = new JDialog(parent, title, true);
                dialog.setUndecorated(true);
                dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
                JPanel main = new JPanel(new BorderLayout(10, 12));
                main.setBackground(WHITE);
                main.setBorder(BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(SOFT_PINK, 1),
                                new EmptyBorder(15, 18, 12, 18)));
                JLabel heading = new JLabel(
                                escapeHtml(title), SwingConstants.CENTER);
                heading.setFont(new Font("Arial", Font.BOLD, 18));
                heading.setForeground(PINK);
                JTextArea messageLabel = new JTextArea(message);
                messageLabel.setFont(new Font("Arial", Font.PLAIN, 13));
                messageLabel.setForeground(DARK);
                messageLabel.setBackground(WHITE);
                messageLabel.setLineWrap(true);
                messageLabel.setWrapStyleWord(true);
                messageLabel.setEditable(false);
                messageLabel.setFocusable(false);
                messageLabel.setOpaque(true);
                messageLabel.setBorder(null);
                messageLabel.setRows(2);
                messageLabel.setColumns(25);
                messageLabel.setForeground(DARK);
                main.add(messageLabel, BorderLayout.CENTER);
                JButton okButton = new JButton("OK");
                okButton.setFont(new Font("Arial", Font.BOLD, 13));
                okButton.setForeground(WHITE);
                okButton.setBackground(PINK);
                okButton.setPreferredSize(new Dimension(90, 34));
                okButton.setFocusPainted(false);
                okButton.setBorderPainted(false);
                okButton.setCursor(
                                new Cursor(Cursor.HAND_CURSOR));
                JPanel buttonPanel = new JPanel();
                buttonPanel.setBackground(WHITE);
                buttonPanel.add(okButton);
                main.add(heading, BorderLayout.NORTH);
                main.add(messageLabel, BorderLayout.CENTER);
                main.add(buttonPanel, BorderLayout.SOUTH);
                okButton.addActionListener(e -> dialog.dispose());
                dialog.setContentPane(main);
                dialog.getRootPane().setDefaultButton(okButton);
                dialog.getRootPane().registerKeyboardAction(
                                e -> dialog.dispose(),
                                KeyStroke.getKeyStroke("ESCAPE"),
                                JComponent.WHEN_IN_FOCUSED_WINDOW);
                dialog.pack();
                int popupHeight = Math.max(
                                160, Math.min(dialog.getHeight(), 240));
                dialog.setSize(320, popupHeight);
                dialog.setMinimumSize(new Dimension(320, 160));
                dialog.setMaximumSize(new Dimension(320, 240));
                dialog.setResizable(false);
                dialog.setLocationRelativeTo(parent);
                dialog.setVisible(true);
        }

        private static String escapeHtml(String text) {
                return text.replace("&", "&amp;")
                                .replace("<", "&lt;")
                                .replace(">", "&gt;")
                                .replace("\"", "&quot;")
                                .replace("'", "&#39;");
        }
}
