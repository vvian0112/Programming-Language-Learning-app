// Programming Language Learning App - Quiz Module (TMF 2954 Project)
// Creator: Member 2 (Noami Anak Zainie, 100135)
// Tester : Member 3 (Vivian Ostavia, 101298)

import java.awt.Color;

/**
 * Colour palettes for the app. Change PALETTE_NUMBER (1, 2, 3 or 4) to try a palette,
 * so the group can decide on the final theme colour.
 */
public class Theme {

    public static final int PALETTE_NUMBER = 4;

    // 1 = Ocean (blue), 2 = Forest (green), 3 = Sunset (orange), 4 = Pink (same colours as the Dashboard)
    private static final Color[][] PALETTES = {
        // background, card, primary, accent, text
        { new Color(0xF2F7FC), Color.WHITE, new Color(0x1E6FD9), new Color(0xFFB703), new Color(0x1B2733) },
        { new Color(0xF3F8F4), Color.WHITE, new Color(0x2F7D5B), new Color(0xF2A541), new Color(0x1E2B24) },
        { new Color(0xFFF6EF), Color.WHITE, new Color(0xE4572E), new Color(0x5B3E96), new Color(0x2E1F1A) },
        { new Color(0xFFE8F0), Color.WHITE, new Color(0xFB699F), new Color(0x4ADD82), new Color(0x333333) },
    };

    private static final Color[] P = PALETTES[PALETTE_NUMBER - 1];

    public static final Color BACKGROUND = P[0];
    public static final Color CARD = P[1];
    public static final Color PRIMARY = P[2];
    public static final Color ACCENT = P[3];
    public static final Color TEXT = P[4];
    public static final Color CORRECT = new Color(0x2E9E5B);
    public static final Color WRONG = new Color(0xD64545);

    private Theme() { }
}
