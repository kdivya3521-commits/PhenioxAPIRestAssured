package com.api.tests;
import static io.restassured.RestAssured.given;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.api.constants.Role;
import com.api.utils.AuthTokenProvider;
import com.api.utils.SpecUtil;

import static com.api.utils.ConfigManager.*;

import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.module.jsv.JsonSchemaValidator;

public class UserDetailsAPITest {
	@Test(description="Verifying the UserDetailsAPI is workign file", groups= {"api","regression","smoke"})
	public void userDetailsAPITest() {
				
		given().spec(SpecUtil.requestSpecWithAuth(Role.FD)).
		when().get("userdetails").
		then().spec(SpecUtil.responseSpec_OK())
		      .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("Response-Schema/UserDetailsAPIResponseSchema.json"));
		
	}

}
