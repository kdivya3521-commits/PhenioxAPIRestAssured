package com.api.tests;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.request.models.UserDetails;
import com.api.services.AuthService;
import com.api.utils.SpecUtil;

import io.restassured.module.jsv.JsonSchemaValidator;

@Listeners(com.listeners.APITestListener.class)
public class LoginAPITest {
	
	
	private UserDetails userDetails;
	private AuthService authService;
	@BeforeMethod(description="Creating reqpayload for the Login API")
	public void setup() {
		userDetails= new UserDetails("iamfd","password");
		authService = new AuthService();
	}
	
	@Test(description="Verifying the LoginAPI with FD",groups = {"api","regression","smoke"})
	public void loginAPITest() {
		authService.login(userDetails).
		then().spec(SpecUtil.responseSpec_OK())
		      .body("message",equalTo("Success"))
		      .and()
		      .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("Response-Schema/LoginAPIResponseSchema.json"));
			  
	}

}
