package com.database.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.database.DatabaseManager;
import com.database.model.CustomerDBModel;

public class CustomerDao {
//Executing the query for the tr_customer table! which will get the details of the customer!

	private static final String CUSTOMER_DETAIL_QUERY = """
			SELECT * FROM tr_customer where id = 533561
			""";
	static Connection connection;
	static CustomerDBModel customerDBModel;

	public static CustomerDBModel getCustomerinfo() {
		try {
			connection = DatabaseManager.getConnection();
			Statement statement = connection.createStatement();
			ResultSet resultset = statement.executeQuery(CUSTOMER_DETAIL_QUERY);

			while (resultset.next()) {
				customerDBModel = new CustomerDBModel(resultset.getString("first_name"),
						resultset.getString("last_name"), resultset.getString("mobile_number"),
						resultset.getString("mobile_number_alt"), resultset.getString("email_id"),
						resultset.getString("email_id_alt"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return customerDBModel;

	}
}
