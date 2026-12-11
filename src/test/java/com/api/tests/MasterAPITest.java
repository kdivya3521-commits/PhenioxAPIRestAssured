package com.api.tests;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.api.utils.SpecUtil;

import io.restassured.module.jsv.JsonSchemaValidator;

import static com.api.utils.AuthTokenProvider.*;

import static com.api.constants.Role.*;
import static com.api.utils.ConfigManager.*;

import static io.restassured.RestAssured.*;

public class MasterAPITest {
	
	@Test(description="Verifying the Master API giving correct response",groups= {"api","regression","smoke"})
	public void masterAPITest() {
	   given().spec(SpecUtil.requestSpecWithAuth(FD)).
	   when().post("master").
	   then().spec(SpecUtil.responseSpec_OK())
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
	
	@Test(description="Verifying if Master API is giving status code for invalid token",groups= {"api","regression","smoke"})
	public void masterAPIInvalidToken() {
		 given().spec(SpecUtil.requestSpec()).
         when().post("master").
         then().spec(SpecUtil.responseSpec_TEXT(401));
		
	}

}
