package com.api.test.datadriven;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import com.api.utils.SpecUtil;
import com.dataproviders.api.bean.UserBean;

import io.restassured.module.jsv.JsonSchemaValidator;

public class LoginAPIDataDrivenTest {
	
	
	
	
	@Test(description="Verifying the LoginAPI with FD",
			groups = {"api","regression","smoke"},
			dataProviderClass=com.dataproviders.DataProvidersUtil.class,
			dataProvider="Login API Data Provider")
	public void loginAPITest(UserBean userBean) {
		given().spec(SpecUtil.requestSpec(userBean)).		
		when().post("login").
		then().spec(SpecUtil.responseSpec_OK())
		      .body("message",equalTo("Success"))
		      .and()
		      .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("Response-Schema/LoginAPIResponseSchema.json"));
			  
	}

}
