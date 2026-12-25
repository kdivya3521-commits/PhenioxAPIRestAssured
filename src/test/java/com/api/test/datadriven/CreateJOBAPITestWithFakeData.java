package com.api.test.datadriven;

import org.hamcrest.Matchers;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.constants.Role;
import com.api.request.models.CreateJobPayload;
import com.api.services.CreateJobService;
import com.api.utils.SpecUtil;

import io.restassured.module.jsv.JsonSchemaValidator;
@Listeners(com.listeners.APITestListener.class)

public class CreateJOBAPITestWithFakeData {
private CreateJobService createJobService;
	
	@BeforeTest(description="Creating Job service instance")
	public void setup() {
		createJobService = new CreateJobService();
	}
	
	@Test(description="Verifying the CreateJOBAPITest response",
			groups= {"api","regression","smoke","faker"},
			dataProviderClass=com.dataproviders.DataProvidersUtil.class,
			dataProvider="Create Job API Faker Data Provider")
	public void createJOBAPITest(CreateJobPayload createJobpayload) {
		
		createJobService.CreateJob(Role.FD, createJobpayload)
		.then().spec(SpecUtil.responseSpec_OK())
		.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("Response-Schema/CreateJOBAPIResponseSchema.json"))
		.body("message",Matchers.equalTo("Job created successfully. "))
		.body("data.mst_service_location_id", Matchers.equalTo(1))
		.body("data.job_number", Matchers.startsWith("JOB_"));
		
	}

}
