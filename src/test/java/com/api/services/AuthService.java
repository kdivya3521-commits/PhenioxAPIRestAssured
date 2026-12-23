package com.api.services;

import static io.restassured.RestAssured.given;

import com.api.request.models.UserDetails;
import com.api.utils.SpecUtil;

import io.restassured.response.Response;

public class AuthService {

	// Service class!! it is going to hold the APIs that belong to the AUTH
	private static final String LOGIN_ENDPOINT = "login";

	public Response login(UserDetails userDetails) {

		Response response = given()
				            .spec(SpecUtil.requestSpec(userDetails))
				            .when()
				            .post(LOGIN_ENDPOINT);
		return response;

	}

}
