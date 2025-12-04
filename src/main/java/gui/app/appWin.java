package gui.app;



        import datasource.DataSource;
        import datasource.SQLDataSource;
        import datasource.SQLiteDataSource;
        import gui.app.DashboardPanel;
        import javax.swing.*;
        import java.awt.*;

public class appWin extends JFrame {
    private table tablePanel;
    private JTextField queryField;
    private JButton runBtn;
    private DashboardPanel dashboard;

    // Change here to switch datasource: sqlite or sql
    private DataSource dataSource;

    public appWin() {
        super("DB Viewer");

        // Choose data source
        dataSource = new SQLiteDataSource(); // or new SQLDataSource();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);

        queryField = new JTextField("SELECT * FROM users;", 40);
        runBtn = new JButton("Run");
        JButton removeDupBtn = new JButton("Remove Duplicates");

        JPanel topPanel = new JPanel();
        topPanel.add(queryField);
        topPanel.add(runBtn);
        topPanel.add(removeDupBtn);

        tablePanel = new table();

        add(topPanel, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);

        runBtn.addActionListener(e -> runQuery());
        removeDupBtn.addActionListener(e -> removeDuplicates());

         dashboard = new DashboardPanel();
        add(dashboard, BorderLayout.EAST);
        // After running a query
        setVisible(true);

    }

    private void runQuery() {
        String query = queryField.getText().trim();
        try {
            tablePanel.loadData(dataSource.executeQuery(query));
            if (dashboard != null) dashboard.loadData(dataSource.executeQuery(query));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void removeDuplicates() {
        String sql = "";

        try {
            if (dataSource instanceof SQLiteDataSource) {
                sql = "DELETE FROM users WHERE id NOT IN (" +
                        "SELECT MIN(id) FROM users GROUP BY name, age" +
                        ")";
                dataSource.executeInsert(sql);
            } else if (dataSource instanceof SQLDataSource) {
                sql = "DELETE u1 FROM users u1 INNER JOIN users u2 " +
                        "WHERE u1.id > u2.id AND u1.name = u2.name AND u1.age = u2.age";
                dataSource.executeInsert(sql);
            }

            // Refresh table
            tablePanel.loadData(dataSource.executeQuery("SELECT * FROM users"));
            JOptionPane.showMessageDialog(this, "Duplicates removed successfully!");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error removing duplicates: " + ex.getMessage());
        }
    }


}
