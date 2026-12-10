package com.api.tests;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

import org.testng.annotations.Test;

import com.api.request.models.UserDetails;
import com.api.utils.SpecUtil;

import static com.api.utils.ConfigManager.*;

import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;

public class LoginAPITest {
	
	@Test(priority = 1)
	public void loginAPITest() {
		UserDetails cred = new UserDetails("iamfd","password");
		given().spec(SpecUtil.requestSpec(cred)).		
		when().post("login").
		then().spec(SpecUtil.responseSpec_OK())
		      .body("message",equalTo("Success"))
		      .and()
		      .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("Response-Schema/LoginAPIResponseSchema.json"));
			  
	}

}
