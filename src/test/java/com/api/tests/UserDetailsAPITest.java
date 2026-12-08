package com.api.tests;
import static io.restassured.RestAssured.given;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.api.constants.Role;
import com.api.utils.AuthTokenProvider;

import static com.api.utils.ConfigManager.*;

import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.module.jsv.JsonSchemaValidator;

public class UserDetailsAPITest {
	@Test(priority = 2)
	public void userDetailsAPITest() {
		
		Header header = new Header("Authorization",AuthTokenProvider.getToken(Role.QC));
		
		given().baseUri(getProperty("BASE_URI"))
		       .header(header)
		       .accept(ContentType.JSON).
		when().get("userdetails").
		then().log().all().statusCode(200)
		      .time(Matchers.lessThan(1000l))
		      .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("Response-Schema/UserDetailsAPIResponseSchema.json"));
		
	}

}
