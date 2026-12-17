package com.database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.api.utils.ConfigManager;
import com.mysql.cj.protocol.Resultset;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class HikariCPDemo {

	public static void main(String[] args) {
		
		HikariConfig hc = new HikariConfig();
		hc.setJdbcUrl(ConfigManager.getProperty("DB_URL"));
		hc.setUsername(ConfigManager.getProperty("DB_USER_NAME"));
		hc.setPassword(ConfigManager.getProperty("DB_PASSWORD"));
		hc.setMaximumPoolSize(10);
		hc.setMinimumIdle(2);
		hc.setConnectionTimeout(10000);
		hc.setIdleTimeout(10000);
		hc.setMaxLifetime(1800000);
		hc.setPoolName("Pheniox Automatoin work");
		
		HikariDataSource ds = new HikariDataSource(hc);
		try {
			Connection connection =ds.getConnection();
			System.out.println(connection);
			
			
			Statement statement =connection.createStatement();
			ResultSet rs =statement.executeQuery("SELECT first_name ,last_name ,mobile_number  from tr_customer");
			while(rs.next()) {
				System.out.println(rs.getString("first_name")+" "+rs.getString("last_name")+" "+rs.getString("mobile_number"));
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ds.close();

	}

}
