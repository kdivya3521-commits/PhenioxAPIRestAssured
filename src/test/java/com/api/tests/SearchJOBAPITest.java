package com.api.tests;

import org.hamcrest.Matchers;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.constants.Role;
import com.api.request.models.SearchJob;
import com.api.services.CreateJobService;
import com.api.utils.SpecUtil;
@Listeners(com.listeners.APITestListener.class)

public class SearchJOBAPITest {
	
	private CreateJobService createJobService;
	private SearchJob searchJobPayload;
	private static final String JOB_NUMBER="JOB_537533";
	
	@BeforeMethod(description="Creating the instance for seach job and creating the payload")
	public void setup() {
		createJobService= new CreateJobService();
		searchJobPayload =new SearchJob(JOB_NUMBER);
	}
	@Test(description="Verifying the SearchJob API Test", groups= {"E2E","SMOKE","REGRESSION"})
	public void searchJobAPITest() {
		createJobService.SearchJob(Role.FD, searchJobPayload).
		then().spec(SpecUtil.responseSpec_OK()).body("message", Matchers.equalTo("Success"));
	}
	

}
