package com.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCDemo {

	public static void main(String[] args) {

		// Step1:Establish the Connection to the Phoenix Database
		// Driver Manager it uses factory design pattern to connect with database
		try {
		Connection connection=	DriverManager.getConnection("jdbc:mysql://64.227.160.186 :3306/SR_DEV", "srdev_ro_automation", "Srdev@123");
		Statement statement =connection.createStatement();
		ResultSet resultSet = statement.executeQuery("SELECT first_name ,last_name ,mobile_number  from tr_customer;");
		while(resultSet.next()) {
			String firstname = resultSet.getString("first_name");
			String lastname = resultSet.getString("last_name");
			String mobileNumber = resultSet.getString("mobile_number");
			System.out.println(firstname+" "+lastname+" "+mobileNumber);
		}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	

	}

}
