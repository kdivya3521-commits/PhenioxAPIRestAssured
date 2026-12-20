package com.api.response.model;

public record CreateJOBData (
	
	 int id,
	 String mst_service_location_id,
	 String mst_platform_id,
	 String mst_warrenty_status_id,
	 String mst_oem_id,
	 int tr_customer_id,
	 int tr_customer_product_id,
	 String job_number) {

}
