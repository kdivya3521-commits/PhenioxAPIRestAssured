package com.api.tests;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.constants.Role;
import com.api.request.models.CreateJobPayload;
import com.api.request.models.Customer;
import com.api.services.CreateJobService;
import com.api.utils.FakerDataGenerator;
import com.api.utils.SpecUtil;
import com.database.dao.CustomerAddressDao;
import com.database.dao.CustomerDao;
import com.database.dao.JobHeadDao;
import com.database.model.CustomerAddressDBModel;
import com.database.model.CustomerDBModel;
import com.database.model.JOBHeadModel;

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

public class CreateJOBAPITestWithFakeData {
	
	private CreateJobPayload createJobPayload;
	private CreateJobService createJobService;
	
	@BeforeMethod(description ="Creating request payload for createJOBAPI and creating Job servie instance")
	public void setup() {
     	
		createJobPayload = FakerDataGenerator.generateFakeCreateJobdata();
		createJobService = new CreateJobService();
	}	
	@Story("CreateJob API Test")
	@Description("Verifying the CreateJOBAPITest response with Fake Data")
	@Severity(SeverityLevel.BLOCKER)
	@Test(description="Verifying the CreateJOBAPITest response",groups= {"api","regression","smoke"})
	public void createJOBAPITest() {
		
	int customerID =	createJobService.CreateJob(Role.FD, createJobPayload)
		.then().spec(SpecUtil.responseSpec_OK())
		.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("Response-Schema/CreateJOBAPIResponseSchema.json"))
		.body("message",Matchers.equalTo("Job created successfully. "))
		.body("data.mst_service_location_id", Matchers.equalTo(1))
		.body("data.job_number", Matchers.startsWith("JOB_"))
		.extract().jsonPath().getInt("data.tr_customer_id");
		
	     Customer expectedCustomerData = createJobPayload.customer();
	     CustomerDBModel actualCustomerData = CustomerDao.getCustomerinfo(customerID);
	     
	     Assert.assertEquals(actualCustomerData.getFirst_name(), expectedCustomerData.first_name());
	     Assert.assertEquals(actualCustomerData.getLast_name(), expectedCustomerData.last_name());
	     Assert.assertEquals(actualCustomerData.getMobile_number(), expectedCustomerData.mobile_number());
	     Assert.assertEquals(actualCustomerData.getMobile_number_alt(), expectedCustomerData.mobile_number_alt());
	     Assert.assertEquals(actualCustomerData.getEmail_id(), expectedCustomerData.email_id());
	     Assert.assertEquals(actualCustomerData.getEmail_id_alt(), expectedCustomerData.email_id_alt());
	     
	     CustomerAddressDBModel customerAddressDBMdoel=CustomerAddressDao.
					getCustomerAddressData(actualCustomerData.getTr_customer_address_id());
			
			System.out.println(customerAddressDBMdoel);
			
			Assert.assertEquals(customerAddressDBMdoel.getFlat_number(),createJobPayload.customer_address().flat_number());
			Assert.assertEquals(customerAddressDBMdoel.getApartment_name(),createJobPayload.customer_address().apartment_name());
			Assert.assertEquals(customerAddressDBMdoel.getStreet_name(),createJobPayload.customer_address().street_name());
			Assert.assertEquals(customerAddressDBMdoel.getLandmark(),createJobPayload.customer_address().landmark());
			Assert.assertEquals(customerAddressDBMdoel.getArea(),createJobPayload.customer_address().area());
			Assert.assertEquals(customerAddressDBMdoel.getPincode(),String.valueOf(createJobPayload.customer_address().pincode()));
			Assert.assertEquals(customerAddressDBMdoel.getCountry(),createJobPayload.customer_address().country());
			Assert.assertEquals(customerAddressDBMdoel.getState(),createJobPayload.customer_address().state());
			
			JOBHeadModel jobHeadData = JobHeadDao.getJobDetails(customerID);
			
			Assert.assertEquals(jobHeadData.mst_service_location_id(),createJobPayload.mst_service_location_id());
			Assert.assertEquals(jobHeadData.mst_platform_id(),createJobPayload.mst_platform_id());
			Assert.assertEquals(jobHeadData.mst_warrenty_status_id(),createJobPayload.mst_warrenty_status_id());
			Assert.assertEquals(jobHeadData.mst_oem_id(),createJobPayload.mst_oem_id());






		
	}

}
