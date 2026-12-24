package com.database;

import java.sql.Connection;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.api.utils.ConfigManager;
import com.api.utils.EnvUtil;
import com.api.utils.VaultDBConfig;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class DatabaseManager {
	private static final Logger LOGGER = LogManager.getLogger(DatabaseManager.class);

	private static boolean isVaultUp = true;
	//private static final String DB_URL = EnvUtil.getValue("DB_URL");
	private static final String DB_URL = loadSecret("DB_URL");
	
	//private static final String DB_USER_NAME = EnvUtil.getValue("DB_USER_NAME");
	private static final String DB_USER_NAME = loadSecret("DB_USER_NAME");
	
	//private static final String DB_PASSWORD = EnvUtil.getValue("DB_PASSWORD");
	private static final String DB_PASSWORD = loadSecret("DB_PASSWORD");
	
	private static final int MAXIMUM_POOL_SIZE = Integer.parseInt(ConfigManager.getProperty("MAXIMUM_POOL_SIZE"));
	private static final int MINIMUM_IDLE_COUNT = Integer.parseInt(ConfigManager.getProperty("MINIMUM_IDLE_COUNT"));
	private static final int CONNECTION_TIMEOUT_IN_SECS = Integer.parseInt(ConfigManager.getProperty("CONNECTION_TIMEOUT_IN_SECS"));
	private static final int IDLE_TIMEOUT_SECS = Integer.parseInt(ConfigManager.getProperty("IDLE_TIMEOUT_SECS"));
	private static final int MAX_LIFE_TIME_IN_MINS = Integer.parseInt(ConfigManager.getProperty("MAX_LIFE_TIME_IN_MINS"));
	private static final String HIKARI_CP_POOL_NAME = ConfigManager.getProperty("HIKARI_CP_POOL_NAME");
	private static  HikariConfig hikariConfig;
	private volatile static HikariDataSource hikariDataSource;
	private static Connection connection;
	// volatile- Any update that happens to this "connection" variable, all the
	// threads will be aware of it.

	private DatabaseManager() {

	}
	
	public static String loadSecret(String key) {
		String value = null;

		if (isVaultUp) {

			value = VaultDBConfig.getSecret(key);
			if (value == null) {
				//System.err.println("Vault is down and some issue with vault");
				LOGGER.error("Vault is down and some issue with vault");
				isVaultUp= false;
			} else {
				//System.out.println("Reading value from Vault");
				LOGGER.info("Vault is down and some issue with vault");

				return value;
			}
		}
		//System.out.println("Reading value form ENV");
		LOGGER.info("Reading value form ENV....");

		value = EnvUtil.getValue(key);
		return value;

	}

	public static void initializePool() {
		
			if (hikariDataSource == null) {//First check which all the parallel threads will enter
				LOGGER.warn("Database connection is not available...Creating HikariDataSource");
				synchronized (DatabaseManager.class) {
					if (hikariDataSource == null) {//only and only for the first Connection request
						hikariConfig = new HikariConfig();
						hikariConfig.setJdbcUrl(DB_URL);
						hikariConfig.setJdbcUrl(DB_URL);
						hikariConfig.setUsername(DB_USER_NAME);
						hikariConfig.setPassword(DB_PASSWORD);
						hikariConfig.setMaximumPoolSize(MAXIMUM_POOL_SIZE);
						hikariConfig.setMinimumIdle(MINIMUM_IDLE_COUNT);
						hikariConfig.setConnectionTimeout(CONNECTION_TIMEOUT_IN_SECS * 1000);// 10 secs
						hikariConfig.setIdleTimeout(IDLE_TIMEOUT_SECS * 1000);
						hikariConfig.setMaxLifetime(MAX_LIFE_TIME_IN_MINS * 60 * 1000);// 30 MINS 30*60*1000
						hikariConfig.setPoolName(HIKARI_CP_POOL_NAME);
						
						hikariDataSource = new HikariDataSource(hikariConfig);
						LOGGER.info("Hikari Data Source is created!");

						
					}
				}
			}
		
	}
	
	public static Connection getConnection() throws SQLException {
		if (hikariDataSource == null) {
			LOGGER.info("Initializing the Database Connection using HikarCP");

			initializePool();
		} else if (hikariDataSource.isClosed()) {
			LOGGER.error("HIKARI DATA SOURCE IS CLOSED");
			throw new SQLException("HIKARI DATA SOURCE IS CLOSED");
		}

		connection = hikariDataSource.getConnection();

		return connection;
	}

}
