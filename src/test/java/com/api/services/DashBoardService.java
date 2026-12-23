package com.api.services;

import static io.restassured.RestAssured.given;

import com.api.constants.Role;
import com.api.utils.SpecUtil;

import io.restassured.response.Response;

public class DashBoardService {
	private static final String COUNT_ENDPOINT = "dashboard/count";
	private static final String DETAILS_ENDPOINT = "dashboard/details";

	public Response dashBoard(Role role) {
		return given().spec(SpecUtil.requestSpecWithAuth(role)).when().get(COUNT_ENDPOINT);
	}

	public Response dashBoardWithNoAuthToken() {
		return given().spec(SpecUtil.requestSpec()).when().get(COUNT_ENDPOINT);
	}

	public Response details(Role role, Object paylod) {
		return given().spec(SpecUtil.requestSpecWithAuth(role)).body(paylod).when().post(DETAILS_ENDPOINT);
	}

}
