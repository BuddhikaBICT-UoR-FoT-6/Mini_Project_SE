package mini_project_se;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.HashSet;
import java.util.Set;
import java.util.Vector;

public class DbTablePanel extends JPanel {

    private final JTable table;
    private final DefaultTableModel model;

    public DbTablePanel(String title, String query) {
        this(title, query, Set.of());
    }

    public DbTablePanel(String title, String query, Set<String> excludeColumns) {
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel(title);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(titleLabel, BorderLayout.NORTH);

        model = new DefaultTableModel();
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        load(query, excludeColumns);
    }

    private void load(String query, Set<String> excludeColumns) {
        Set<String> excludeLower = new HashSet<>();
        for (String col : excludeColumns) {
            if (col != null) {
                excludeLower.add(col.toLowerCase());
            }
        }

        try (Connection con = MyConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {

            ResultSetMetaData meta = rs.getMetaData();
            int columnCount = meta.getColumnCount();

            Vector<String> columnNames = new Vector<>();
            Vector<Integer> includeIndexes = new Vector<>();
            for (int i = 1; i <= columnCount; i++) {
                String label = meta.getColumnLabel(i);
                String name = (label == null || label.isBlank()) ? meta.getColumnName(i) : label;
                if (!excludeLower.contains(name.toLowerCase())) {
                    columnNames.add(name);
                    includeIndexes.add(i);
                }
            }

            model.setColumnIdentifiers(columnNames);
            model.setRowCount(0);

            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                for (int idx : includeIndexes) {
                    row.add(rs.getObject(idx));
                }
                model.addRow(row);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading data: " + ex.getMessage());
        }
    }
}
