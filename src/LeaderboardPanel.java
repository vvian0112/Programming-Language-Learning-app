// Programming Language Learning App - Quiz Module (TMF 2954 Project)
// Creator: Member 2 (Noami Anak Zainie, 100135)
// Tester : Member 3 (add name)

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.io.IOException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

/**
 * Top 5 leaderboard for the Dashboard: each user's best quiz percentage.
 * Call refresh() after a quiz so the table shows the newest scores.
 */
public class LeaderboardPanel extends JPanel {

    private static final int TOP = 5;
    private static final String TABLE = "table";
    private static final String EMPTY = "empty";

    private final ScoreStorage storage;
    private final CardLayout cards = new CardLayout();
    private final JPanel body = new JPanel(cards);
    private final JLabel emptyLabel = new JLabel("No scores yet", SwingConstants.CENTER);
    private final DefaultTableModel model = new DefaultTableModel(new Object[] {"Rank", "Username", "Best %"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    public LeaderboardPanel(ScoreStorage storage) {
        this.storage = storage;
        setLayout(new BorderLayout(0, 8));
        setBackground(Theme.CARD);
        setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel title = new JLabel("Leaderboard - Top " + TOP);
        title.setFont(new Font("Arial", Font.BOLD, 17));
        title.setForeground(Theme.TEXT);

        JTable table = new JTable(model);
        table.setName("leaderboardTable");
        table.setRowHeight(22);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setForeground(Theme.TEXT);
        table.setGridColor(Theme.BACKGROUND);
        table.setSelectionBackground(Theme.BACKGROUND);
        table.setSelectionForeground(Theme.TEXT);
        table.setFocusable(false);
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(center);
        table.getColumnModel().getColumn(2).setCellRenderer(center);
        table.getColumnModel().getColumn(0).setMaxWidth(60);

        JTableHeader header = table.getTableHeader();
        header.setReorderingAllowed(false);
        header.setBackground(Theme.PRIMARY);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 13));

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setOpaque(false);
        tablePanel.add(header, BorderLayout.NORTH);
        tablePanel.add(table, BorderLayout.CENTER);

        emptyLabel.setName("leaderboardEmpty");
        emptyLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        emptyLabel.setForeground(Theme.TEXT);

        body.setOpaque(false);
        body.add(tablePanel, TABLE);
        body.add(emptyLabel, EMPTY);

        add(title, BorderLayout.NORTH);
        add(body, BorderLayout.CENTER);
        refresh();
    }

    /** Reload the best result of each user from the storage. */
    public void refresh() {
        model.setRowCount(0);
        try {
            List<QuizResult> best = storage.getBestPerUser(TOP);
            int rank = 1;
            for (QuizResult r : best) {
                model.addRow(new Object[] {rank++, r.getPlayerName(), Math.round(r.getPercentage()) + "%"});
            }
            emptyLabel.setText("No scores yet");
        } catch (IOException e) {
            emptyLabel.setText("Could not read scores: " + e.getMessage());
        }
        cards.show(body, model.getRowCount() == 0 ? EMPTY : TABLE);
    }
}
