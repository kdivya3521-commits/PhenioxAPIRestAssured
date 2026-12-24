package com.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.database.DatabaseManager;
import com.database.model.MapJobProblemModel;

public class MapJobProblemDao {
	
	private static final Logger LOGGER = LogManager.getLogger(MapJobProblemDao.class);

	private static final String PROBLEM_QUERY = """
			SELECT * FROM map_job_problem mjp where tr_job_head_id =?;
			""";
	private static Connection connection;
	static MapJobProblemModel mapJobProblemModel;

	private MapJobProblemDao() {

	}

	public static MapJobProblemModel getProductInfo(int productID) {
		try {
			LOGGER.info("Getting the DB Connection from DB Manager ");
			connection = DatabaseManager.getConnection();
			PreparedStatement ps = connection.prepareStatement(PROBLEM_QUERY);
			ps.setInt(1, productID);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				mapJobProblemModel = new MapJobProblemModel(rs.getInt("id"), rs.getInt("tr_job_head_id"),
						rs.getInt("mst_problem_id"), rs.getString("remark"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return mapJobProblemModel;

	}

}
