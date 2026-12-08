package com.api.tests;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;

import static com.api.utils.AuthTokenProvider.*;

import static com.api.constants.Role.*;
import static com.api.utils.ConfigManager.*;

import static io.restassured.RestAssured.*;

public class MasterAPITest {
	
	@Test(priority = 4)
	public void masterAPITest() {
	   given().baseUri(getProperty("BASE_URI"))
	          .header("Authorization",getToken(FD))
	          .contentType("")
	          .log().uri()
	          .log().headers()
	          .log().method().
	   when().post("master").
	   then().log().all().statusCode(200)
	         .time(Matchers.lessThan(1000l))
	         .body("message",Matchers.equalTo("Success"))
	         .body("data", Matchers.notNullValue())
	         .body("data",Matchers.hasKey("mst_oem"))
	         .body("data",Matchers.hasKey("mst_model"))
	         .body("$", Matchers.hasKey("message"))
	         .body("data.mst_oem.size()",Matchers.greaterThan(0))
	         .body("data.mst_model.size()",Matchers.greaterThan(0))
	         .body("data.mst_oem.id",Matchers.everyItem(Matchers.notNullValue()))
	         .body("data.mst_oem.name",Matchers.everyItem(Matchers.notNullValue()))
	         .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("Response-Schema/MasterAPIResponseShema.json"));
	     
	}
	
	@Test
	public void masterAPIInvalidToken() {
		 given().baseUri(getProperty("BASE_URI"))
         .contentType("")
         .log().uri()
         .log().headers()
         .log().method().
         when().post("master").
         then().log().all().statusCode(401);
		
	}

}
