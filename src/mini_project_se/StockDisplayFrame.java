package mini_project_se;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.Vector;

public class StockDisplayFrame extends JFrame {
    private JTable stockTable;
    private DefaultTableModel model;

    public StockDisplayFrame() {
        setTitle("Current Stock");
        setSize(800, 400);
        setLocationRelativeTo(null);

        model = new DefaultTableModel();
        stockTable = new JTable(model);

        // Define columns for JTable based on currentstock table structure
        model.addColumn("Product Code");
        model.addColumn("Quantity Available");

        loadStockData();

        add(new JScrollPane(stockTable));
        setVisible(true); 
    }

    private void loadStockData() {
        try (Connection con = MyConnection.getConnection()) {
            String query = "SELECT productcode, quantity FROM currentstock";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getString("productcode"));
                row.add(rs.getInt("quantity"));
                model.addRow(row); 
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading stock data: " + ex.getMessage());
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StockDisplayFrame frame = new StockDisplayFrame();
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
