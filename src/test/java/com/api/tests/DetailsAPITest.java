package com.api.tests;

import org.hamcrest.Matchers;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.constants.Role;
import com.api.request.models.Detail;
import com.api.services.DashBoardService;
import com.api.utils.SpecUtil;
@Listeners(com.listeners.APITestListener.class)

public class DetailsAPITest {

	private DashBoardService dashBoardService;
	private Detail detailPayload;

	@BeforeMethod(description = "Instantiating the Dashboard Service and creating detailpayload")
	public void setUp() {

		dashBoardService = new DashBoardService();
		detailPayload = new Detail("created_today");
	}
	@Test(description="Verifying the DetailsAPI with FD",groups = {"api","regression","smoke"})
	public void detailAPITest() {
		dashBoardService.details(Role.FD,detailPayload).
		then().spec(SpecUtil.responseSpec_OK()).
		body("message",Matchers.equalTo("Success"));
	}

}
