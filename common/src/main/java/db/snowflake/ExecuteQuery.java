package db.snowflake;

import java.sql.ResultSet;
import java.sql.Statement;
import db.exceptions.DatabaseException;
import lombok.extern.java.Log;

@Log
public class ExecuteQuery {


	@Deprecated // Use SnowFlakeQueries
	public String executeQuery(String sqlQuery, String queryColumn) throws Throwable {
		String queryResult = null;
		queryColumn=queryColumn.toUpperCase();
		
		try {
			Statement statement = SnowFlakeDBConnection.getSnowflakeConnection().createStatement();
			ResultSet resultSet = statement.executeQuery(sqlQuery);
			while (resultSet.next()) {
				queryResult = resultSet.getString(queryColumn);
				if (queryResult==null) {
					log.warning(" Query have fetch no result.");
					throw new DatabaseException( " -----> Query have fetch no result.");
				}

			}

		} catch (Exception e) {
			log.warning(e.getCause().getMessage());
			throw e.getCause();
		}
		return queryResult;
	}

	@Deprecated // Use SnowFlakeQueries
	public void insertQuery(String sqlQuery) throws Throwable{
		try {
			Statement statement = SnowFlakeDBConnection.getSnowflakeConnection().createStatement();
			ResultSet resultSet = statement.executeQuery(sqlQuery);
			while (resultSet.next()) {
				System.out.println(resultSet);
			}
		} catch (Exception e) {
			log.warning(e.getCause().getMessage());
			throw e.getCause();
		}
	}
}
