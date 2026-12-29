package com.api.utils;

import org.hamcrest.Matchers;

import com.api.constants.Role;
import com.api.filters.AuthTokenFilter;
import com.api.filters.SensitiveDataFilter;

import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecUtil {
	// Get ,Del

	@Step("Setting up the BaseURI,Content Type as Application/Json and attaching the Sensitive Data filter")
	public static RequestSpecification requestSpec() {

		RequestSpecification requestSpecification = new RequestSpecBuilder()
				.setBaseUri(ConfigManager.getProperty("BASE_URI")).setContentType(ContentType.JSON)
				.setAccept(ContentType.JSON).addFilter(new SensitiveDataFilter())
				.addFilter(new AllureRestAssured())
				// .log(LogDetail.URI)
				// .log(LogDetail.METHOD)
				// .log(LogDetail.HEADERS)
				// .log(LogDetail.BODY)
				.build();
		return requestSpecification;
	}

	// Post
	@Step("Setting up the BaseURI,Content Type as Application/Json and attaching the Sensitive Data filter with payload")

	public static RequestSpecification requestSpec(Object payload) {
		RequestSpecification requestSpecification = new RequestSpecBuilder()
				.setBaseUri(ConfigManager.getProperty("BASE_URI")).setContentType(ContentType.JSON)
				.setAccept(ContentType.JSON).setBody(payload).addFilter(new SensitiveDataFilter())
				.addFilter(new AllureRestAssured())
				// .log(LogDetail.URI)
				// .log(LogDetail.METHOD)
				// .log(LogDetail.HEADERS)
				.build();
		return requestSpecification;
	}

	@Step("Setting up the BaseURI,Content Type as Application/Json and attaching the Sensitive Data filter with role and payload")

	public static RequestSpecification requestSpec(Role role, Object payload) {
		RequestSpecification requestSpecification = new RequestSpecBuilder()
				.setBaseUri(ConfigManager.getProperty("BASE_URI")).setContentType(ContentType.JSON)
				.setAccept(ContentType.JSON)
				.setBody(payload)
				.addFilter(new AuthTokenFilter(role))
				.addFilter(new SensitiveDataFilter())
				.addFilter(new AllureRestAssured())
				// .log(LogDetail.URI)
				// .log(LogDetail.METHOD)
				// .log(LogDetail.HEADERS)
				// .log(LogDetail.BODY)
				.build();
		return requestSpecification;
	}

	@Step("Setting up the BaseURI,Content Type as Application/Json and attaching the Sensitive Data filter with role")

	public static RequestSpecification requestSpecWithAuth(Role role) {
		RequestSpecification requsetSpecifcation = new RequestSpecBuilder()
				.setBaseUri(ConfigManager.getProperty("BASE_URI")).setContentType(ContentType.JSON)
				.setAccept(ContentType.JSON).addFilter(new AuthTokenFilter(role))
				.addFilter(new SensitiveDataFilter())
				.addFilter(new AllureRestAssured())
				// .log(LogDetail.URI)
				// .log(LogDetail.METHOD)
				// .log(LogDetail.HEADERS)
				// .log(LogDetail.BODY)
				.build();
		return requsetSpecifcation;
	}

	// Repsonse spec
	@Step("Expecting the Response to have status 200,Content Type as Application/json and responst time less than 1000	")

	public static ResponseSpecification responseSpec_OK() {

		ResponseSpecification reponseSpecification = new ResponseSpecBuilder().expectContentType(ContentType.JSON)
				.expectStatusCode(200).expectResponseTime(Matchers.lessThan(1000L))
				// .log(LogDetail.ALL)
				.build();
		return reponseSpecification;

	}

	@Step("Expecting the Response to have status code,Content Type as Application/json and responst time less than 1000	")

	public static ResponseSpecification responseSpec_JSON(int statusCode) {
		ResponseSpecification reponseSpecification = new ResponseSpecBuilder().expectContentType(ContentType.JSON)
				.expectStatusCode(statusCode).expectResponseTime(Matchers.lessThan(1000L))
				// .log(LogDetail.ALL)
				.build();
		return reponseSpecification;

	}

	@Step("Expecting the Response to have status ,Content Type text and responst time less than 1000	")

	public static ResponseSpecification responseSpec_TEXT(int statusCode) {
		ResponseSpecification responseSpecification = new ResponseSpecBuilder().expectStatusCode(statusCode)
				.expectResponseTime(Matchers.lessThan(1000l))
				// .log(LogDetail.ALL)
				.build();

		return responseSpecification;
	}

}
