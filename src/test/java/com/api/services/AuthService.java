package com.api.services;

import static io.restassured.RestAssured.given;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.api.utils.SpecUtil;

import io.qameta.allure.Step;
import io.restassured.response.Response;

public class AuthService {

	// Service class!! it is going to hold the APIs that belong to the AUTH
	private static final String LOGIN_ENDPOINT = "login";
	private static final Logger LOGGER = LogManager.getLogger(AuthService.class);

	@Step("Perform login request with the user credentials")
	public Response login(Object userDetails) {
		LOGGER.info("Making loging request for the payload {}",userDetails);

		Response response = given()
				            .spec(SpecUtil.requestSpec(userDetails))
				            .when()
				            .post(LOGIN_ENDPOINT);
		return response;

	}

}
