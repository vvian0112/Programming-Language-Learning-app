
// Programming Language Learning App - Application Configuration
// TMF 2954 Project
// Creator: Vivian Ostavia (101298)
// Purpose: Centralizes application window dimensions and display settings
// Tester: Noami 

import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JDialog;

public final class AppConfig {

    public static final int WIDTH = 360;
    public static final int HEIGHT = 640;
    // Legacy field retained for compatibility.
    // Internal methods use getWindowSize() instead.
    @Deprecated
    public static final Dimension WINDOW_SIZE = new Dimension(WIDTH, HEIGHT);
    // Private constructor prevents object creation
    private AppConfig() {
        throw new UnsupportedOperationException(
                "AppConfig is a utility class.");
    }

    public static Dimension getWindowSize() {
        return new Dimension(WIDTH, HEIGHT);
    }

    public static void applyWindowSettings(JFrame frame) {

        if (frame == null) {
            throw new IllegalArgumentException(
                    "Frame cannot be null.");
        }

        Dimension size = getWindowSize();
        frame.setSize(size);
        frame.setMinimumSize(size);
        frame.setMaximumSize(size);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
    }

    public static void applyDialogSettings(JDialog dialog) {

        if (dialog == null) {
            throw new IllegalArgumentException(
                    "Dialog cannot be null.");
        }

        Dimension size = getWindowSize();
        dialog.setSize(size);
        dialog.setMinimumSize(size);
        dialog.setMaximumSize(size);
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(null);
    }
}
