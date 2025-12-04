package gui.app;

import models.QueryResult;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class table extends JScrollPane {
    private JTable table;

    public table() {
        table = new JTable();
        setViewportView(table);
    }

    public void loadData(QueryResult result) {
        DefaultTableModel model = new DefaultTableModel();
        for (String col : result.columns) {
            model.addColumn(col);
        }

        for (Object[] row : result.rows) {
            model.addRow(row);
        }

        table.setModel(model);
    }


}