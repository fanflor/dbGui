package datasource;

import models.QueryResult;

public interface DataSource {
    QueryResult executeQuery(String query) throws Exception;
    void executeInsert(String query) throws Exception;
}
