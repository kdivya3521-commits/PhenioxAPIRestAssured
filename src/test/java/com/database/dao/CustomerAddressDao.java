package com.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.database.DatabaseManager;
import com.database.model.CustomerAddressDBModel;

public class CustomerAddressDao {

	private static final String CUSTOMER_ADDRESS_QUERY = """
			SELECT
			flat_number,
			apartment_name,
			street_name,
			landmark,
			area,
			pincode,
			country,
			state

			FROM tr_customer_address where id=?

						""";
	private static Connection connection;
	static CustomerAddressDBModel customerAddressDBModel;

	private CustomerAddressDao() {

	}

	public static CustomerAddressDBModel getCustomerAddressData(int customerAddressID) {

		try {
			connection = DatabaseManager.getConnection();
			PreparedStatement ps = connection.prepareStatement(CUSTOMER_ADDRESS_QUERY);
			ps.setInt(1, customerAddressID);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				customerAddressDBModel = new CustomerAddressDBModel(rs.getString("flat_number"),
						rs.getString("apartment_name"), rs.getString("street_name"), rs.getString("landmark"),
						rs.getString("area"), rs.getString("pincode"), rs.getString("country"), rs.getString("state"));
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return customerAddressDBModel;

	}

}
