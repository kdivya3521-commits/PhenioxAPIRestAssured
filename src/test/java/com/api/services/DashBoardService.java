package com.api.services;

import static io.restassured.RestAssured.given;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.api.constants.Role;
import com.api.utils.SpecUtil;

import io.qameta.allure.Step;
import io.restassured.response.Response;

public class DashBoardService {
	private static final String COUNT_ENDPOINT = "dashboard/count";
	private static final String DETAILS_ENDPOINT = "dashboard/details";
	private static final Logger LOGGER = LogManager.getLogger(DashBoardService.class);
	@Step("Making the Count API Request for the role")
	public Response dashBoard(Role role) {
		LOGGER.info("Making Count Api call to endpoint {} with Role {}", COUNT_ENDPOINT, role);
		return given().spec(SpecUtil.requestSpecWithAuth(role)).when().get(COUNT_ENDPOINT);
	}
	@Step("Making the Count API Request without Auth Token")
	public Response dashBoardWithNoAuthToken() {
		LOGGER.info("Making Count Api call to endpoint {} without Role", COUNT_ENDPOINT);
		return given().spec(SpecUtil.requestSpec()).when().get(COUNT_ENDPOINT);
	}
	@Step("Making the Details API Request")
	public Response details(Role role, Object paylod) {
		LOGGER.info("Making detail Api call to endpoint {} with payload {}", DETAILS_ENDPOINT, paylod);
		return given().spec(SpecUtil.requestSpecWithAuth(role)).body(paylod).when().post(DETAILS_ENDPOINT);
	}

}
