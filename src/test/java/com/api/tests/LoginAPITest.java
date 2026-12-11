package com.api.tests;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.api.request.models.UserDetails;
import com.api.utils.SpecUtil;

import io.restassured.module.jsv.JsonSchemaValidator;

public class LoginAPITest {
	
	
	private UserDetails userDetails;
	
	@BeforeMethod(description="Creating reqpayload for the Login API")
	public void setup() {
		userDetails= new UserDetails("iamfd","password");
	}
	
	@Test(description="Verifying the LoginAPI with FD",groups = {"api","regression","smoke"})
	public void loginAPITest() {
		given().spec(SpecUtil.requestSpec(userDetails)).		
		when().post("login").
		then().spec(SpecUtil.responseSpec_OK())
		      .body("message",equalTo("Success"))
		      .and()
		      .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("Response-Schema/LoginAPIResponseSchema.json"));
			  
	}

}
