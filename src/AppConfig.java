// Programming Language Learning App - Application Configuration (TMF 2954 Project)
// Creator: Member 3 (Vivian Ostavia, 101298)
// Purpose: Centralizes application window dimensions and display settings
// to maintain a consistent interface.

import java.awt.Dimension;
import javax.swing.JDialog;

public class AppConfig {

    // Default application window size
    public static final int WIDTH = 360;
    public static final int HEIGHT = 640;
    public static final Dimension WINDOW_SIZE = new Dimension(WIDTH, HEIGHT);
    // Apply the standard window settings
    public static void applyWindowSettings(javax.swing.JFrame frame) {
        frame.setSize(WINDOW_SIZE);
        frame.setMinimumSize(WINDOW_SIZE);
        frame.setMaximumSize(WINDOW_SIZE);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
    }

    public static void applyDialogSettings(JDialog dialog) {
        dialog.setSize(WINDOW_SIZE);
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(null);
    }
}
