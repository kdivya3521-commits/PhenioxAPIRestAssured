package com.api.tests;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.request.models.UserDetails;
import com.api.services.AuthService;
import com.api.utils.SpecUtil;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.module.jsv.JsonSchemaValidator;

@Listeners(com.listeners.APITestListener.class)
@Epic("User Management")
@Feature("Authentication via API")
public class LoginAPITest {
	
	
	private UserDetails userDetails;
	private AuthService authService;
	@BeforeMethod(description="Creating reqpayload for the Login API")
	public void setup() {
		userDetails= new UserDetails("iamfd","password");
		authService = new AuthService();
	}
	
	@Story("Verify Login API is working with Role FD")
	@Description("Checking Login API endpoint with FD Cred")
	@Severity(SeverityLevel.BLOCKER)	
	@Test(description="Verifying the LoginAPI with FD",groups = {"api","regression","smoke"})
	public void loginAPITest() {
		authService.login(userDetails).
		then().spec(SpecUtil.responseSpec_OK())
		      .body("message",equalTo("Success"))
		      .and()
		      .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("Response-Schema/LoginAPIResponseSchema.json"));
			  
	}

}
