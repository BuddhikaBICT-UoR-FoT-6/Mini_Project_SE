package mini_project_se;

import javax.swing.*;
import java.awt.*;

public class ReportsPanel extends JPanel {

    public ReportsPanel() {
        setLayout(new BorderLayout());

        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab(
                "Profit / Loss",
                new DbTablePanel(
                        "Profit / Loss Report",
                        """
                        SELECT
                            s.productcode,
                            p.productname,
                            c.fullname AS customer_name,
                            s.quantity,
                            s.revenue,
                            (p.costprice * s.quantity) AS totalCost,
                            (s.revenue - (p.costprice * s.quantity)) AS profit_loss
                        FROM salesinfo s
                        JOIN products p ON s.productcode = p.productcode
                        JOIN customers c ON s.customercode = c.customercode
                        """
                )
        );

        tabs.addTab(
                "Transactions",
                new DbTablePanel(
                        "Transaction Report",
                        """
                        SELECT
                            si.date,
                            si.productcode,
                            si.customercode,
                            si.quantity AS quantity_sold
                        FROM salesinfo si
                        JOIN currentstock cs ON si.productcode = cs.productcode
                        """
                )
        );

        tabs.addTab(
                "Inventory",
                new DbTablePanel(
                        "Inventory Report",
                        "SELECT productcode, quantity FROM currentstock"
                )
        );

        tabs.addTab(
                "Suppliers",
                new DbTablePanel(
                        "Supplier Report",
                        "SELECT sid, suppliercode, fullname, location, mobile FROM suppliers"
                )
        );

        add(tabs, BorderLayout.CENTER);
    }
}
