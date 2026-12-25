package com.api.test.datadriven;

import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.services.AuthService;
import com.api.utils.SpecUtil;
import com.dataproviders.api.bean.UserBean;

import io.restassured.module.jsv.JsonSchemaValidator;
@Listeners(com.listeners.APITestListener.class)

public class LoginAPIDataDrivenTestExcel {
	private AuthService authService;

	@BeforeMethod(description = "Setting up the Auth service reference")
	public void setup() {
		authService = new AuthService();
	}

	@Test(description = "Verifying the LoginAPI with FD", groups = { "api", "regression",
			"smoke" }, dataProviderClass = com.dataproviders.DataProvidersUtil.class, dataProvider = "Login API Excel Data Provider")
	public void loginAPITest(UserBean userBean) {
		authService.login(userBean)
		           .then()
		           .spec(SpecUtil.responseSpec_OK())
		           .body("message", equalTo("Success")).and()
				   .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("Response-Schema/LoginAPIResponseSchema.json"));
	}

}
