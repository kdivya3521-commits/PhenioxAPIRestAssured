package com.api.utils;

import static io.restassured.RestAssured.given;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.api.constants.Role;
import com.api.request.models.UserDetails;

import io.restassured.http.ContentType;

public class AuthTokenProvider {

	private static Map<Role, String> tokenCache = new ConcurrentHashMap<Role, String>();

	private AuthTokenProvider() {

	}

	public static String getToken(Role role) {

		if (tokenCache.containsKey(role)) {
			return tokenCache.get(role);
		}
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

		tokenCache.put(role, token);
		return token;
	}

}
