package com.api.tests;

import java.util.ArrayList;
import java.util.List;

import org.hamcrest.Matchers;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.constants.Model;
import com.api.constants.OEM;
import com.api.constants.Platform;
import com.api.constants.Problem;
import com.api.constants.Product;
import com.api.constants.Role;
import com.api.constants.ServiceLocation;
import com.api.constants.Warrenty;
import com.api.request.models.CreateJobPayload;
import com.api.request.models.Customer;
import com.api.request.models.CustomerAddress;
import com.api.request.models.CustomerProduct;
import com.api.request.models.Problems;
import com.api.services.CreateJobService;
import com.api.utils.DateTimeUtil;
import com.api.utils.SpecUtil;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.module.jsv.JsonSchemaValidator;
@Listeners(com.listeners.APITestListener.class)
@Epic("Job Management")
@Feature("Create Job ")
public class CreateJOBAPITest {
	
	private CreateJobPayload createJobpayload;
	private CreateJobService createJobService;
	
	@BeforeMethod(description ="Creating request payload for createJOBAPI and createing Jobservice")
	public void setup() {
		Customer customer = new Customer("Divyasai", "Kandiboina", "7780646703", "7789456789", "k.divya4521@gmail.com", "k.divya2521@gmail.com");
		CustomerAddress  customeraddrss= new CustomerAddress("Sri sai nagar", "Madhapur", "Ayyapa society", "hyderabad", "telanaganga", 534260, "hyderabad", "India");
		CustomerProduct customerproduct = new CustomerProduct(DateTimeUtil.getDataTimeDaysAgo(10), "19706536639557", "19706536639557", "19706536639557", DateTimeUtil.getDataTimeDaysAgo(10), Product.NEXUS_2.getCode(),Model.NEXUS_2_BLUE.getCode());
		Problems problems = new Problems(Problem.POOR_BATTERY_LIFE.getCode(), "Battery Issue");
		List<Problems> problemsList = new ArrayList<Problems>();
		problemsList.add(problems);
		createJobpayload = new CreateJobPayload(ServiceLocation.SERVICE_LOCATION_A.getCode(),Platform.FD.getCode(),Warrenty.IN_WARRENTY.getCode(),OEM.GOOGLE.getCode(), customer, customeraddrss, customerproduct, problemsList);
		createJobService = new CreateJobService();
	}
	@Story("CreateJob API Test")
	@Description("Verifying the CreateJOBAPITest response")
	@Severity(SeverityLevel.BLOCKER)
	
	@Test(description="Verifying the CreateJOBAPITest response",groups= {"api","regression","smoke"},
	      retryAnalyzer=com.api.retry.RetryAnalyzer.class)
	public void createJOBAPITest() {
		
		createJobService.CreateJob(Role.FD, createJobpayload)
		.then().spec(SpecUtil.responseSpec_OK())
		.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("Response-Schema/CreateJOBAPIResponseSchema.json"))
		.body("message",Matchers.equalTo("Job created successfully. "))
		.body("data.mst_service_location_id", Matchers.equalTo(1))
		.body("data.job_number", Matchers.startsWith("JOB_"));
		
	}

}
