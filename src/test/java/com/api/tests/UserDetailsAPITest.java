package com.api.tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.constants.Role;
import com.api.services.UserService;
import com.api.utils.SpecUtil;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.module.jsv.JsonSchemaValidator;


@Epic("User Management")
@Feature("User Details Service")
@Listeners(com.listeners.APITestListener.class)

public class UserDetailsAPITest {
	private UserService userService;

	@BeforeMethod(description = "Setting up the UserService instance")
	public void setUp() {
		userService = new UserService();

	}
	@Story("User Details API")
	@Description("Verify the user details API is shown correctly")
	@Severity(SeverityLevel.CRITICAL)
	@Test(description = "Verifying the UserDetailsAPI is workign file", groups = { "api", "regression", "smoke" })
	public void userDetailsAPITest() {

		userService.userDetails(Role.FD).then().spec(SpecUtil.responseSpec_OK()).body(
				JsonSchemaValidator.matchesJsonSchemaInClasspath("Response-Schema/UserDetailsAPIResponseSchema.json"));

	}

}
