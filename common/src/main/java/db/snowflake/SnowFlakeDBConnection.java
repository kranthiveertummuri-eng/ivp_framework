package db.snowflake;

import db.queries.SnowFlakeModel;
import lombok.extern.java.Log;

import java.sql.Connection;
import java.sql.DriverManager;

import static java.util.Objects.isNull;

@Log
public class SnowFlakeDBConnection {
	private static SnowFlakeDBConnection ourInstance;
	private static String WAREHOUSE;


	private static SnowFlakeDBConnection getInstance() {
		if (isNull(ourInstance)) {
			ourInstance = new SnowFlakeDBConnection();
		}
		return ourInstance;
	}




	private Connection createConnection() {
		try {
			final Connection connection;
			Class.forName("com.snowflake.client.jdbc.SnowflakeDriver");
		} catch (ClassNotFoundException ex) {
			System.err.println("Driver not found");
			log.info("Driver not found");
		}

		try {
			SnowFlakeParameters snowFlakeModel = new SnowFlakeParameters();
			return DriverManager.getConnection(snowFlakeModel.snowFlakeConnectionString(), snowFlakeModel.snowFlakeParameters());

		} catch (Exception e) {
			log.info("DB Connection Error --> +" + e.getMessage());
		}

		return null;
	}

	public static Connection getSnowflakeConnection() {
		Connection connection=null;
		try {
			connection = getInstance().createConnection();
			//log.info("SnowFlake DB connected ");

		}catch(Exception e){
			log.info("SnowFlake DB Error --> "+ e.getMessage());
		}

		return connection;


	}
}
