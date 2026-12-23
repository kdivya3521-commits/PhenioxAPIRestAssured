package com.api.services;

import static com.api.constants.Role.FD;
import static io.restassured.RestAssured.given;

import com.api.constants.Role;
import com.api.utils.SpecUtil;

import io.restassured.response.Response;

public class DashBoardService {
	private static final String DASHBOARD_COUNT_ENDPOINT="dashboard/count";
	
	public Response dashBoard(Role role) {
	return	given().spec(SpecUtil.requestSpecWithAuth(role)).
		when().get(DASHBOARD_COUNT_ENDPOINT);
	}
	public Response dashBoardWithNoAuthToken() {
		return	given().spec(SpecUtil.requestSpec()).
			when().get(DASHBOARD_COUNT_ENDPOINT);
		}

}
