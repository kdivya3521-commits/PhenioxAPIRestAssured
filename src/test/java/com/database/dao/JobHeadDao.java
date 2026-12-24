package com.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.database.DatabaseManager;
import com.database.model.JOBHeadModel;

public class JobHeadDao {
	private static final Logger LOGGER = LogManager.getLogger(JobHeadDao.class);

	private static final String JOB_QUERY="""
			SELECT * FROM tr_job_head where tr_customer_id =?
			""";
	private static Connection connection;
	private static JOBHeadModel jobHeadModel;
	private JobHeadDao() {
		
	}
	public static JOBHeadModel getJobDetails(int tr_customer_id) {
		try {
			LOGGER.info("Getting the DB Connection from DB Manager ");

			connection=	DatabaseManager.getConnection();
			PreparedStatement ps =connection.prepareStatement(JOB_QUERY);
			ps.setInt(1, tr_customer_id);
			ResultSet rs =ps.executeQuery();
			while(rs.next()) {
				jobHeadModel =new JOBHeadModel(
						rs.getInt("tr_customer_id"),
						rs.getInt("tr_customer_product_id"),
						rs.getInt("mst_service_location_id"),
						rs.getInt("mst_platform_id"),
						rs.getInt("mst_warrenty_status_id"),
						rs.getInt("mst_oem_id"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return jobHeadModel;
	}

}
