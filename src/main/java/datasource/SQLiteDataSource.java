package datasource;

import models.QueryResult;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SQLiteDataSource implements DataSource {
    private static final String URL = "jdbc:sqlite:local.db";

    @Override
    public QueryResult executeQuery(String query) throws SQLException {
        QueryResult result = new QueryResult();
        try (Connection conn = DriverManager.getConnection(URL);
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            ResultSetMetaData md = rs.getMetaData();
            int colCount = md.getColumnCount();
            result.columns = new ArrayList<>();
            for (int i = 1; i <= colCount; i++) {
                result.columns.add(md.getColumnLabel(i));
            }

            result.rows = new ArrayList<>();
            while (rs.next()) {
                Object[] row = new Object[colCount];
                for (int i = 0; i < colCount; i++) row[i] = rs.getObject(i + 1);
                result.rows.add(row);
            }
        }
        return result;
    }

    @Override
    public void executeInsert(String query) throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL);
             Statement st = conn.createStatement()) {
            st.executeUpdate(query);
        }
    }
}