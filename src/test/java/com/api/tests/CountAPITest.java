package com.api.tests;

import org.hamcrest.Matchers;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.constants.Role;
import com.api.services.DashBoardService;
import com.api.utils.SpecUtil;

import io.restassured.module.jsv.JsonSchemaValidator;
@Listeners(com.listeners.APITestListener.class)

public class CountAPITest {
	
	private DashBoardService dashBoardService;
	@BeforeMethod(description ="Creating DashBoard service instance")
	public void setup() {
		dashBoardService= new DashBoardService();
	}
	
	@Test(description="Verifying the count APITest response",groups= {"api","regression","smoke"})
	public void countAPITest() {
		
		dashBoardService.dashBoard(Role.FD).
		then().spec(SpecUtil.responseSpec_OK())
		.body("message",Matchers.equalTo("Success"))
		.body("data",Matchers.notNullValue())
		.body("data.size()",Matchers.equalTo(3))
		.body("data.count",Matchers.everyItem(Matchers.greaterThanOrEqualTo(0)))
		.body("data.label", Matchers.everyItem(Matchers.not(Matchers.blankOrNullString())))
		.body("data.key", Matchers.containsInAnyOrder("pending_for_delivery","created_today","pending_fst_assignment"))
		.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("Response-Schema/CountAPIResponseSchema.json"));
				
	}
	@Test
	public void countAPITest_negativewithoutAuthToken() {
		
		dashBoardService.dashBoardWithNoAuthToken().
		then().spec(SpecUtil.responseSpec_TEXT(401));
		
	}

}
