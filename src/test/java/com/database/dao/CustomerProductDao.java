package com.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.database.DatabaseManager;
import com.database.model.CustomerProductDBModel;

public class CustomerProductDao {
	private static final Logger LOGGER = LogManager.getLogger(CustomerProductDao.class);

	private static final String PRODUCT_QUERY = """
			SELECT * FROM tr_customer_product where id =?

			""";
	static Connection connection;
	static CustomerProductDBModel customerDb;

	private CustomerProductDao() {

	}

	public static CustomerProductDBModel getCustomerProductInfo(int productId) {
		try {
			LOGGER.info("Getting the DB Connection from DB Manager ");
			connection = DatabaseManager.getConnection();
			PreparedStatement ps = connection.prepareStatement(PRODUCT_QUERY);
			ps.setInt(1, productId);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				customerDb = new CustomerProductDBModel(rs.getInt("tr_customer_id"), rs.getInt("mst_model_id"),
						rs.getString("dop"), rs.getString("popurl"), rs.getString("imei2"), rs.getString("imei1"),
						rs.getString("serial_number"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.err.println(e.getMessage());
		}
		return customerDb;
	}

}
