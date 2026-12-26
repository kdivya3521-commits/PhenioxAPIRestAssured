package com.api.services;

import static io.restassured.RestAssured.given;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.api.constants.Role;
import com.api.utils.SpecUtil;

import io.qameta.allure.Step;
import io.restassured.response.Response;

public class MasterService {
	private static final String MASTER_ENDPOINT ="master";
	private static final Logger LOGGER= LogManager.getLogger(MasterService.class);
	
	@Step("Making Master details request")
	public Response masterDetails(Role role) {
		LOGGER.info("Making Master API Call to end point {} with Role {}",MASTER_ENDPOINT,role);
	return 	given().spec(SpecUtil.requestSpecWithAuth(role)).
		   when().post(MASTER_ENDPOINT);
	}
	@Step("Making Master details request with no Token")
	public Response masterDetailsNoAuthToken() {
		LOGGER.info("Making Master API Call to end point {} without Role ",MASTER_ENDPOINT);

		return 	given().spec(SpecUtil.requestSpec()).
			   when().post(MASTER_ENDPOINT);
		}

}
