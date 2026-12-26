// Programming Language Learning App - Custom Message Module (TMF 2954 Project)
// Creator: Member 3 (Vivian Ostavia, 101298)
// Purpose: Displays customized popup messages for application notifications
// and user feedback.

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AppMessage {

    private static final Color PINK = Color.decode("#FB699F");
    private static final Color SOFT_PINK = Color.decode("#FE9FC6");
    private static final Color DARK = Color.decode("#333333");
    private static final Color WHITE = Color.WHITE;
    public static void show(JFrame parent, String message, String title) {

        JDialog dialog = new JDialog(parent, title, true);
        dialog.setUndecorated(true);
        dialog.setSize(340, 175);
        dialog.setLocationRelativeTo(parent);
        JPanel main = new JPanel(new BorderLayout(10, 12));
        main.setBackground(WHITE);
        main.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(SOFT_PINK, 1),
                new EmptyBorder(15, 18, 12, 18)
        ));

        // Title
        JLabel heading = new JLabel(title, SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 18));
        heading.setForeground(PINK);
        // Message with fixed width and automatic wrapping
        JLabel messageLabel = new JLabel(
                "<html><div style='width:270px; text-align:center;'>"
                        + message
                        + "</div></html>",
                SwingConstants.CENTER
        );

        messageLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        messageLabel.setForeground(DARK);

        // OK button
        JButton okButton = new JButton("OK");
        okButton.setFont(new Font("Arial", Font.BOLD, 13));
        okButton.setForeground(WHITE);
        okButton.setBackground(PINK);
        okButton.setPreferredSize(new Dimension(90, 34));
        okButton.setFocusPainted(false);
        okButton.setBorderPainted(false);
        okButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(WHITE);
        buttonPanel.add(okButton);
        main.add(heading, BorderLayout.NORTH);
        main.add(messageLabel, BorderLayout.CENTER);
        main.add(buttonPanel, BorderLayout.SOUTH);
        okButton.addActionListener(e -> dialog.dispose());
        dialog.setContentPane(main);
        dialog.getRootPane().setDefaultButton(okButton);
        dialog.setVisible(true);
    }
}
