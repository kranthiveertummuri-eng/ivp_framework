package db.snowflake;

import lombok.SneakyThrows;
import lombok.extern.java.Log;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Log
public class SnowFlakeQueries {
    private static HashMap<String, Map<String, Object>> cache = new HashMap<>();

    public static Map<String, Object> executeQuery(String query) {
        try {
            Map<String, Object> resultSetAsMap = resultSetToMap(SnowFlakeDBConnection.getSnowflakeConnection().createStatement().executeQuery(query));
            return resultSetAsMap;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static List<String> executeQueryList(String query) {
        try {
            List<String> resultList = resultSetToList(SnowFlakeDBConnection.getSnowflakeConnection().createStatement().executeQuery(query));
            return resultList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static Map<String, Object> executeQueryCached(String query) {
        if (cache.containsKey(query)) {
            return cache.get(query);
        }
        Map<String, Object> resultSetAsMap = executeQuery(query);
        cache.put(query, resultSetAsMap);
        return resultSetAsMap;
    }

    @SneakyThrows
    private static Map<String, Object> resultSetToMap(ResultSet resultSet) {
        Map<String, Object> resultMap = new HashMap<>();
        ResultSetMetaData metaData = resultSet.getMetaData();
        int columnCount = metaData.getColumnCount();
        resultSet.next();

        for (int i = 1; i <= columnCount; i++) {
            String columnName = metaData.getColumnName(i);
            Object columnValue = resultSet.getObject(i);
            resultMap.put(columnName, columnValue);

        }

        return resultMap;
    }

    @SneakyThrows
    private static List<String> resultSetToList(ResultSet resultSet) {
        List<String> result = new ArrayList<>();
        while (resultSet.next()){
            result.add((String) resultSet.getObject(1));
        }
        return result;
    }
}
