package com.api.test.datadriven;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import com.api.request.models.UserDetails;
import com.api.utils.SpecUtil;
import com.dataproviders.api.bean.UserBean;

import io.restassured.module.jsv.JsonSchemaValidator;

public class LoginAPIDataDrivenTestExcel {
	
	
	
	
	@Test(description="Verifying the LoginAPI with FD",
			groups = {"api","regression","smoke"},
			dataProviderClass=com.dataproviders.DataProvidersUtil.class,
			dataProvider="Login API Excel Data Provider")
	public void loginAPITest(UserDetails userDetails) {
		given().spec(SpecUtil.requestSpec(userDetails)).		
		when().post("login").
		then().spec(SpecUtil.responseSpec_OK())
		      .body("message",equalTo("Success"))
		      .and()
		      .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("Response-Schema/LoginAPIResponseSchema.json"));
			  
	}

}
