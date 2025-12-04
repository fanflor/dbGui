package gui.app;

import models.QueryResult;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DashboardPanel extends JPanel {
    private JComboBox<String> columnSelector;
    private JLabel averageLabel;
    private JLabel minLabel;
    private JLabel maxLabel;

    private QueryResult currentData;

    public DashboardPanel() {
        setLayout(new GridLayout(4, 2, 10, 10));

        columnSelector = new JComboBox<>();
        averageLabel = new JLabel("-");
        minLabel = new JLabel("-");
        maxLabel = new JLabel("-");

        add(new JLabel("Select column:"));
        add(columnSelector);
        add(new JLabel("Average:"));
        add(averageLabel);
        add(new JLabel("Min:"));
        add(minLabel);
        add(new JLabel("Max:"));
        add(maxLabel);

        columnSelector.addActionListener(e -> updateStats());
    }

    public void loadData(QueryResult result) {
        this.currentData = result;

        // Populate column selector
        columnSelector.removeAllItems();
        for (String col : result.columns) {
            columnSelector.addItem(col);
        }

        updateStats();
    }

    private void updateStats() {
        if (currentData == null) return;

        String selectedCol = (String) columnSelector.getSelectedItem();
        if (selectedCol == null) return;

        int colIndex = currentData.columns.indexOf(selectedCol);
        if (colIndex < 0) return;

        double sum = 0;
        double min = Double.MAX_VALUE;
        double max = Double.MIN_VALUE;
        int count = 0;

        for (Object[] row : currentData.rows) {
            try {
                double val = Double.parseDouble(row[colIndex].toString());
                sum += val;
                if (val < min) min = val;
                if (val > max) max = val;
                count++;
            } catch (Exception ex) {
                // skip non-numeric
            }
        }

        if (count > 0) {
            averageLabel.setText(String.format("%.2f", sum / count));
            minLabel.setText(String.valueOf(min));
            maxLabel.setText(String.valueOf(max));
        } else {
            averageLabel.setText("-");
            minLabel.setText("-");
            maxLabel.setText("-");
        }
    }
}
