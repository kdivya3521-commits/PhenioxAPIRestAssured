package com.api.tests;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;

import static com.api.constants.Role.*;
import static com.api.utils.AuthTokenProvider.*;

import static com.api.utils.ConfigManager.*;

import static io.restassured.RestAssured.*;

public class CountAPITest {
	
	@Test(priority = 3)
	public void countAPITest() {
		
		given().baseUri(getProperty("BASE_URI"))
		.and()
		.header("Authorization",getToken(FD))
		.log().uri()
		.log().headers()
		.log().method().
		when().get("dashboard/count").
		then().log().all()
		.statusCode(200)
		.and()
		.time(Matchers.lessThan(1000l))
		.and()
		.body("message",Matchers.equalTo("Success"))
		.body("data",Matchers.notNullValue())
		.body("data.size()",Matchers.equalTo(3))
		.body("data.count",Matchers.everyItem(Matchers.greaterThanOrEqualTo(0)))
		.body("data.label", Matchers.everyItem(Matchers.not(Matchers.blankOrNullString())))
		.body("data.key", Matchers.containsInAnyOrder("pending_for_delivery","created_today","pending_fst_assignment"))
		.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("Response-Schema/CountAPIResponseSchema.json"));
				
	}
	@Test
	public void countAPITest_negativewithoutAuthToken() {
		
		given().baseUri(getProperty("BASE_URI"))
		.and()
		.log().uri()
		.log().headers()
		.log().method().
		when().get("dashboard/count").
		then().log().all()
		.statusCode(401);
		
	}

}
