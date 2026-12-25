package com.api.utils;

import org.hamcrest.Matchers;

import com.api.constants.Role;
import com.api.filters.SensitiveDataFilter;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecUtil {
	// Get ,Del
	public static RequestSpecification requestSpec() {

		RequestSpecification requestSpecification = new RequestSpecBuilder()
				.setBaseUri(ConfigManager.getProperty("BASE_URI")).setContentType(ContentType.JSON)
				.setAccept(ContentType.JSON)
				.addFilter(new SensitiveDataFilter())
				// .log(LogDetail.URI)
				// .log(LogDetail.METHOD)
				// .log(LogDetail.HEADERS)
				// .log(LogDetail.BODY)
				.build();
		return requestSpecification;
	}

	// Post
	public static RequestSpecification requestSpec(Object payload) {
		RequestSpecification requestSpecification = new RequestSpecBuilder()
				.setBaseUri(ConfigManager.getProperty("BASE_URI")).setContentType(ContentType.JSON)
				.setAccept(ContentType.JSON).setBody(payload).addFilter(new SensitiveDataFilter())
				// .log(LogDetail.URI)
				// .log(LogDetail.METHOD)
				// .log(LogDetail.HEADERS)
				.build();
		return requestSpecification;
	}

	public static RequestSpecification requestSpec(Role role, Object payload) {
		RequestSpecification requestSpecification = new RequestSpecBuilder()
				.setBaseUri(ConfigManager.getProperty("BASE_URI")).setContentType(ContentType.JSON)
				.setAccept(ContentType.JSON).addHeader("Authorization", AuthTokenProvider.getToken(role))
				.setBody(payload)
				.addFilter(new SensitiveDataFilter())
				// .log(LogDetail.URI)
				// .log(LogDetail.METHOD)
				// .log(LogDetail.HEADERS)
				// .log(LogDetail.BODY)
				.build();
		return requestSpecification;
	}

	public static RequestSpecification requestSpecWithAuth(Role role) {
		RequestSpecification requsetSpecifcation = new RequestSpecBuilder()
				.setBaseUri(ConfigManager.getProperty("BASE_URI")).setContentType(ContentType.JSON)
				.setAccept(ContentType.JSON).addHeader("Authorization", AuthTokenProvider.getToken(role))
				.addFilter(new SensitiveDataFilter())
				// .log(LogDetail.URI)
				// .log(LogDetail.METHOD)
				// .log(LogDetail.HEADERS)
				// .log(LogDetail.BODY)
				.build();
		return requsetSpecifcation;
	}

	// Repsonse spec
	public static ResponseSpecification responseSpec_OK() {

		ResponseSpecification reponseSpecification = new ResponseSpecBuilder().expectContentType(ContentType.JSON)
				.expectStatusCode(200).expectResponseTime(Matchers.lessThan(1000L))
				// .log(LogDetail.ALL)
				.build();
		return reponseSpecification;

	}

	public static ResponseSpecification responseSpec_JSON(int statusCode) {
		ResponseSpecification reponseSpecification = new ResponseSpecBuilder().expectContentType(ContentType.JSON)
				.expectStatusCode(statusCode).expectResponseTime(Matchers.lessThan(1000L))
				// .log(LogDetail.ALL)
				.build();
		return reponseSpecification;

	}

	public static ResponseSpecification responseSpec_TEXT(int statusCode) {
		ResponseSpecification responseSpecification = new ResponseSpecBuilder().expectStatusCode(statusCode)
				.expectResponseTime(Matchers.lessThan(1000l))
				// .log(LogDetail.ALL)
				.build();

		return responseSpecification;
	}

}
