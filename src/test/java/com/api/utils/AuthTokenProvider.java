package com.api.utils;

import static io.restassured.RestAssured.given;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.api.constants.Role;
import com.api.request.models.UserDetails;
import com.api.services.AuthService;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;

public class AuthTokenProvider {

	private static Map<Role, String> tokenCache = new ConcurrentHashMap<Role, String>();
	private static final Logger LOGGER = LogManager.getLogger(AuthTokenProvider.class);


	private AuthTokenProvider() {

	}
	@Step("Getting the Auth Token from AuthToken Provider")

	public static String getToken(Role role) {
		LOGGER.info("Checking the Token is cached or not for the role {}",role);
		if (tokenCache.containsKey(role)) {
			return tokenCache.get(role);
		}
		LOGGER.info("Token not found  for the role {},",role);

		UserDetails userDetails = null;
		if (role == Role.FD) {
			userDetails = new UserDetails("iamfd", "password");
		} else if (role == Role.SUP) {
			userDetails = new UserDetails("iamsup", "password");

		} else if (role == Role.ENG) {
			userDetails = new UserDetails("iameng", "password");

		} else if (role == Role.QC) {
			userDetails = new UserDetails("iamqc", "password");
		}

		String token = given().baseUri(ConfigManager.getProperty("BASE_URI")).contentType(ContentType.JSON)
				.accept(ContentType.JSON).body(userDetails).when().post("login").then().extract().body().jsonPath()
				.getString("data.token");
		LOGGER.info("Caching  the Token  for the role {}",role);

		tokenCache.put(role, token);
		return token;
	}
	
	public static synchronized String refreshToken(Role role) {
	    tokenCache.remove(role); // 1. Delete the expired token from cache
	    return getToken(role);   // 2. Call your existing getToken() to log in again and cache the new one
	}


}
