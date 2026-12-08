package com.api.tests;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

import org.testng.annotations.Test;

import com.api.pojos.UserDetails;
import static com.api.utils.ConfigManager.*;

import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;

public class LoginAPITest {
	
	@Test(priority = 1)
	public void loginAPITest() {
		UserDetails cred = new UserDetails("iamfd","password");
		given().baseUri(getProperty("BASE_URI"))
				.and()
				.contentType(ContentType.JSON)
				.and()
				.accept(ContentType.JSON)
				.and()
				.body(cred)
				.log().uri()
				.log().method()
				.log().headers()
				.log().body().
		when().post("login").
		then().log().all().statusCode(200)
		      .time(lessThan(1000l))
		      .and()
		      .body("message",equalTo("Success"))
		      .and()
		      .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("Response-Schema/LoginAPIResponseSchema.json"));
			  
	}

}
