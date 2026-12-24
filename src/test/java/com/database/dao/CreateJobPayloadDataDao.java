package com.database.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.database.DatabaseManager;
import com.dataproviders.api.bean.CreateJobBean;

public class CreateJobPayloadDataDao {
	private static final Logger LOGGER = LogManager.getLogger(DatabaseManager.class);

	private static final String SQL_QUERY = """
			SELECT
			mst_service_location_id,
			mst_platform_id,
			mst_warrenty_status_id,
			mst_oem_id,
			first_name,
			last_name,
			mobile_number,
			mobile_number_alt,
			email_id,
			email_id_alt,
			flat_number,
			apartment_name,
			street_name,
			landmark,
			area,
			pincode,
			country,
			state,
			mst_model_id,
			dop,
			popurl,
			imei2,
			imei1,
			serial_number,
			mst_problem_id,
			remark

			FROM tr_customer
			INNER JOIN tr_customer_address
			ON tr_customer.tr_customer_address_id = tr_customer_address.id

			INNER JOIN tr_customer_product
			ON tr_customer_product.tr_customer_id= tr_customer.id

			INNER JOIN tr_job_head
			ON tr_job_head.tr_customer_id= tr_customer.id

			INNER JOIN map_job_problem
			ON map_job_problem.tr_job_head_id= tr_job_head.id
			LIMIT 5;

						""";
	private CreateJobPayloadDataDao() {
		
	}

	public static List<CreateJobBean> getCreateJobPayload() {
		Connection connection;
		Statement statement;
		ArrayList<CreateJobBean> CreateJobBeanList = new ArrayList<CreateJobBean>();
		try {
			LOGGER.info("Creating the DB Connection from DataBase Manager using HikarCP");
			connection = DatabaseManager.getConnection();
			statement = connection.createStatement();
			LOGGER.info("Executing the query -{}",SQL_QUERY);

			ResultSet resultset = statement.executeQuery(SQL_QUERY);
			while (resultset.next()) {
				CreateJobBean createJobBean = new CreateJobBean();

				createJobBean.setMst_service_location_id(resultset.getString("mst_service_location_id"));
				createJobBean.setMst_platform_id(resultset.getString("mst_platform_id"));
				createJobBean.setMst_warrenty_status_id(resultset.getString("mst_warrenty_status_id"));
				createJobBean.setMst_oem_id(resultset.getString("mst_oem_id"));
				createJobBean.setCustomer__first_name(resultset.getString("first_name"));
				createJobBean.setCustomer__last_name(resultset.getString("last_name"));
				createJobBean.setCustomer__mobile_number(resultset.getString("mobile_number"));
				createJobBean.setCustomer__mobile_number_alt(resultset.getString("mobile_number_alt"));
				createJobBean.setCustomer__email_id(resultset.getString("email_id"));
				createJobBean.setCustomer__email_id_alt(resultset.getString("email_id_alt"));
				createJobBean.setCustomer_address__flat_number(resultset.getString("flat_number"));
				createJobBean.setCustomer_address__apartment_name(resultset.getString("apartment_name"));
				createJobBean.setCustomer_address__street_name(resultset.getString("street_name"));
				createJobBean.setCustomer_address__landmark(resultset.getString("landmark"));
				createJobBean.setCustomer_address__area(resultset.getString("area"));
				createJobBean.setCustomer_address__pincode(resultset.getString("pincode"));
				createJobBean.setCustomer_address__country(resultset.getString("country"));
				createJobBean.setCustomer_address__state(resultset.getString("state"));
				createJobBean.setCustomer_product__mst_model_id(resultset.getString("mst_model_id"));
				createJobBean.setCustomer_product__dop(resultset.getString("dop"));
				createJobBean.setCustomer_product__popurl(resultset.getString("popurl"));
				createJobBean.setCustomer_product__imei1(resultset.getString("imei1"));
				createJobBean.setCustomer_product__imei2(resultset.getString("imei2"));
				createJobBean.setCustomer_product__serial_number(resultset.getString("serial_number"));
				createJobBean.setProblems__id(resultset.getString("mst_problem_id"));
				createJobBean.setProblems__remark(resultset.getString("remark"));
				createJobBean.setCustomer_product__product_id("1");
				CreateJobBeanList.add(createJobBean);
			}

		} catch (SQLException e) {
			LOGGER.error("SQL Exeception",e);

			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return CreateJobBeanList;
	}
}
