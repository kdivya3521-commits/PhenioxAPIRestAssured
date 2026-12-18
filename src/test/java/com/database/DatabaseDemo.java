package com.database;

import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseDemo {

/*	public static void main(String[] args) {
		DatabaseManager.createConnection();
		DatabaseManager.createConnection();


	} */
	
	public static void main(String[] args) {
		try {
			Connection connection =DatabaseManager.getConnection();
			System.out.println(connection);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
