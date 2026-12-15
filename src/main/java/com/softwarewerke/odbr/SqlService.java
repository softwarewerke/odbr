package com.softwarewerke.odbr;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class SqlService {

    private static String JDBC_NOT_AVAILABLE = "JDBC ODBC not available";

    private final OdbcConfig odbcConfig;

    public SqlService(OdbcConfig odbcConfig) {
        this.odbcConfig = odbcConfig;
    }

    public static boolean isJdbcOdbcAvailable() {
        try {
            Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        } catch (LinkageError e) {
            return false;
        }
    }

    public SqlResponse execute(List<String> statements) {

        SqlResponse sqlResponse = new SqlResponse();

        if (!isJdbcOdbcAvailable()) {
            log.debug(statements.toString());
            log.error(JDBC_NOT_AVAILABLE);
            sqlResponse.getResults().add(error(JDBC_NOT_AVAILABLE));
            return sqlResponse;
        }

        try (Connection connection = DriverManager.getConnection(odbcConfig.getDsn(), odbcConfig.getUser(), odbcConfig.getPass());) {

            connection.setAutoCommit(false);
            boolean committed = false;

            List<List<SqlResponse.Col>> result = null;
            try {
                try (Statement statement = connection.createStatement()) {

                    for (String sql : statements) {

                        if (sql.startsWith("--")) continue;

                        log.info("Execute: {}", sql);
                        if (".quit".equalsIgnoreCase(sql)) {
                            System.exit(0);
                        }
                        if (statement.execute(sql)) {
                            result = resultSetCols(statement.getResultSet());
                        } else {
                            result = countMap(statement.getUpdateCount());
                        }
                        sqlResponse.getResults().add(result);
                        log.debug("Result: {}", result);
                    }
                }
                connection.commit();
                committed = true;
            } finally {
                if (!committed) {
                    rollbackQuietly(connection);
                }
            }
            return sqlResponse;
        } catch (SQLException e) {
            log.error(e.getMessage());
            sqlResponse.getResults().add(error(e.getMessage()));
        }

        return sqlResponse;
    }

    private List<List<SqlResponse.Col>> error(String error) {
        List<List<SqlResponse.Col>> list = new ArrayList<>();
        List<SqlResponse.Col> row = new ArrayList<>();
        row.add(new SqlResponse.ColError(error));
        list.add(row);
        return list;
    }

    private List<List<SqlResponse.Col>> countMap(int updateCount) {
        List<List<SqlResponse.Col>> list = new ArrayList<>();
        List<SqlResponse.Col> row = new ArrayList<>();
        row.add(new SqlResponse.ColValue("count", "int", updateCount));
        list.add(row);
        return list;
    }

    private List<List<SqlResponse.Col>> resultSetCols(ResultSet resultSet) throws SQLException {

        List<List<SqlResponse.Col>> list = new ArrayList<>();

        try {
            ResultSetMetaData metaData = resultSet.getMetaData();
            int cols = metaData.getColumnCount();

            while (resultSet.next()) {
                List<SqlResponse.Col> row = new ArrayList<>();
                for (int i = 1; i <= cols; i++) {
                    row.add(new SqlResponse.ColValue(
                            metaData.getColumnName(i),
                            metaData.getColumnTypeName(i),
                            resultSet.getObject(i))
                    );
                }
                list.add(row);
            }
        } finally {
            resultSet.close();
        }
        return list;
    }

    private void rollbackQuietly(Connection connection) {
        try {
            connection.rollback();
            log.info("Rollback done");
        } catch (SQLException e) {
            log.error("Rollback failed: {}", e.getMessage());
        }
    }
}
