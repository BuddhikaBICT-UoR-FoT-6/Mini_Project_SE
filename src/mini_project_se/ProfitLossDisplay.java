package mini_project_se;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.Vector;

public class ProfitLossDisplay extends JFrame {
    private JTable table;
    private DefaultTableModel model;

    public ProfitLossDisplay() {
        setTitle("Profit and Loss Calculation");
        setSize(800, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        model = new DefaultTableModel();
        table = new JTable(model);
        
        model.addColumn("Product Code");
        model.addColumn("Product Name");
        model.addColumn("Customer Name");
        model.addColumn("Quantity Sold");
        model.addColumn("Total Revenue");
        model.addColumn("Total Cost");
        model.addColumn("Profit/Loss");

        loadData();

        add(new JScrollPane(table));
        
        setVisible(true);
        
        initComponents();
    }

    private void loadData() {
        try (Connection con = MyConnection.getConnection()) {
            String query = """
                SELECT 
                    s.productcode, p.productname, c.fullname, 
                    s.quantity, s.revenue, (p.costprice * s.quantity) AS totalCost, 
                    (s.revenue - (p.costprice * s.quantity)) AS profit_loss 
                FROM salesinfo s
                JOIN products p ON s.productcode = p.productcode
                JOIN customers c ON s.customercode = c.customercode
                """;
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getString("productcode"));
                row.add(rs.getString("productname"));
                row.add(rs.getString("fullname"));
                row.add(rs.getInt("quantity"));
                row.add(rs.getDouble("revenue"));
                row.add(rs.getDouble("totalCost"));
                row.add(rs.getDouble("profit_loss"));
                model.addRow(row);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading data: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ProfitLossDisplay frame = new ProfitLossDisplay();
            frame.setVisible(true);
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
