package com.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.database.DatabaseManager;
import com.database.model.CustomerDBModel;

public class CustomerDao {
//Executing the query for the tr_customer table! which will get the details of the customer!
	private static final Logger LOGGER = LogManager.getLogger(CustomerDao.class);

	private static final String CUSTOMER_DETAIL_QUERY = """
			SELECT * FROM tr_customer where id = ?
			""";
	static Connection connection;
	static CustomerDBModel customerDBModel;
	
	private CustomerDao() {
		
	}

	public static CustomerDBModel getCustomerinfo(int customerId) {
		try {
			LOGGER.info("Getting the DB Connection from DB Manager ");
			connection = DatabaseManager.getConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(CUSTOMER_DETAIL_QUERY);
			preparedStatement.setInt(1, customerId);
			ResultSet resultset = preparedStatement.executeQuery();

			while (resultset.next()) {
				customerDBModel = new CustomerDBModel(resultset.getInt("id"),resultset.getString("first_name"),
						resultset.getString("last_name"), resultset.getString("mobile_number"),
						resultset.getString("mobile_number_alt"), resultset.getString("email_id"),
						resultset.getString("email_id_alt"),
						resultset.getInt("tr_customer_address_id"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return customerDBModel;

	}
}
