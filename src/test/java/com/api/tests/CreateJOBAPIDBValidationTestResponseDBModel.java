package com.api.tests;

import java.util.ArrayList;
import java.util.List;

import org.hamcrest.Matchers;
import org.testng.Assert;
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
import com.api.response.model.CreateJOBResponseModel;
import com.api.services.CreateJobService;
import com.api.utils.DateTimeUtil;
import com.api.utils.SpecUtil;
import com.database.dao.CustomerAddressDao;
import com.database.dao.CustomerDao;
import com.database.dao.CustomerProductDao;
import com.database.dao.JobHeadDao;
import com.database.dao.MapJobProblemDao;
import com.database.model.CustomerAddressDBModel;
import com.database.model.CustomerDBModel;
import com.database.model.CustomerProductDBModel;
import com.database.model.JOBHeadModel;
import com.database.model.MapJobProblemModel;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
@Listeners(com.listeners.APITestListener.class)
@Epic("Job Management")
@Feature("Create Job ")

public class CreateJOBAPIDBValidationTestResponseDBModel {

	private CreateJobPayload createJobpayload;
	private Customer customer;
	private CustomerAddress customeraddrss;
	private CustomerProduct customerproduct;
	private CreateJobService createJobService;

	@BeforeMethod(description = "Creating request payload for createJOBAPI and creating job service instance")
	public void setup() {
		createJobService= new CreateJobService();
		customer = new Customer("Divyasai", "Kandiboina", "7780646703", "7789456789", "k.divya4521@gmail.com",
				"k.divya2521@gmail.com");
		customeraddrss = new CustomerAddress("Sri sai nagar", "Madhapur", "Ayyapa society", "hyderabad", "telanaganga",
				534260, "hyderabad", "India");
		customerproduct = new CustomerProduct(DateTimeUtil.getDataTimeDaysAgo(10), "13026536612257", "13026536612257",
				"13026536612257", DateTimeUtil.getDataTimeDaysAgo(10), Product.NEXUS_2.getCode(),
				Model.NEXUS_2_BLUE.getCode());
		Problems problems = new Problems(Problem.POOR_BATTERY_LIFE.getCode(), "Battery Issue");
		List<Problems> problemsList = new ArrayList<Problems>();
		problemsList.add(problems);
		createJobpayload = new CreateJobPayload(ServiceLocation.SERVICE_LOCATION_A.getCode(), Platform.FD.getCode(),
				Warrenty.IN_WARRENTY.getCode(), OEM.GOOGLE.getCode(), customer, customeraddrss, customerproduct,
				problemsList);
	}
	@Story("CreateJob API Test")
	@Description("Verifying the CreateJOBAPITest response DB Model")
	@Severity(SeverityLevel.BLOCKER)
	@Test(description = "Verifying the CreateJOBAPITest response", groups = { "api", "regression", "smoke" })
	public void createJOBAPITest() {

		Response response = createJobService.CreateJob(Role.FD, createJobpayload)
				.then().spec(SpecUtil.responseSpec_OK())
				.body(JsonSchemaValidator
						.matchesJsonSchemaInClasspath("Response-Schema/CreateJOBAPIResponseSchema.json"))
				.body("message", Matchers.equalTo("Job created successfully. "))
				.body("data.mst_service_location_id", Matchers.equalTo(1))
				.body("data.job_number", Matchers.startsWith("JOB_")).extract().response();

		CreateJOBResponseModel createjobResopnse = response.as(CreateJOBResponseModel.class);

		System.out.println(createjobResopnse);
		int tr_customer_id = createjobResopnse.data().tr_customer_id();

		CustomerDBModel customerDBModel = CustomerDao.getCustomerinfo(tr_customer_id);

		System.out.println(customerDBModel);

		Assert.assertEquals(customer.first_name(), customerDBModel.getFirst_name());
		Assert.assertEquals(customer.last_name(), customerDBModel.getLast_name());
		Assert.assertEquals(customer.mobile_number(), customerDBModel.getMobile_number());
		Assert.assertEquals(customer.mobile_number_alt(), customerDBModel.getMobile_number_alt());
		Assert.assertEquals(customer.email_id(), customerDBModel.getEmail_id());
		Assert.assertEquals(customer.email_id_alt(), customerDBModel.getEmail_id_alt());

		CustomerAddressDBModel customerAddressDBMdoel = CustomerAddressDao
				.getCustomerAddressData(customerDBModel.getTr_customer_address_id());

		System.out.println(customerAddressDBMdoel);

		Assert.assertEquals(customerAddressDBMdoel.getFlat_number(), customeraddrss.flat_number());
		Assert.assertEquals(customerAddressDBMdoel.getApartment_name(), customeraddrss.apartment_name());
		Assert.assertEquals(customerAddressDBMdoel.getStreet_name(), customeraddrss.street_name());
		Assert.assertEquals(customerAddressDBMdoel.getLandmark(), customeraddrss.landmark());
		Assert.assertEquals(customerAddressDBMdoel.getArea(), customeraddrss.area());
		Assert.assertEquals(customerAddressDBMdoel.getPincode(), String.valueOf(customeraddrss.pincode()));
		Assert.assertEquals(customerAddressDBMdoel.getCountry(), customeraddrss.country());
		Assert.assertEquals(customerAddressDBMdoel.getState(), customeraddrss.state());

		int tr_customer_product_id = createjobResopnse.data().tr_customer_product_id();

		CustomerProductDBModel customerProductDBData = CustomerProductDao
				.getCustomerProductInfo(tr_customer_product_id);
		Assert.assertEquals(customerProductDBData.dop(), customerproduct.dop());
		Assert.assertEquals(customerProductDBData.popurl(), customerproduct.popurl());
		Assert.assertEquals(customerProductDBData.imei1(), customerproduct.imei1());

		Assert.assertEquals(customerProductDBData.serial_number(), customerproduct.serial_number());

		Assert.assertEquals(customerProductDBData.mst_model_id(), customerproduct.mst_model_id());

		int tr_job_head_id = createjobResopnse.data().id();
		MapJobProblemModel problemDBData = MapJobProblemDao.getProductInfo(tr_job_head_id);

		Assert.assertEquals(problemDBData.mst_problem_id(), createJobpayload.problems().get(0).id());
		Assert.assertEquals(problemDBData.remark(), createJobpayload.problems().get(0).remark());
		
		JOBHeadModel jobHeadData = JobHeadDao.getJobDetails(tr_customer_id);
		
		Assert.assertEquals(jobHeadData.mst_service_location_id(),createJobpayload.mst_service_location_id());
		Assert.assertEquals(jobHeadData.mst_platform_id(),createJobpayload.mst_platform_id());
		Assert.assertEquals(jobHeadData.mst_warrenty_status_id(),createJobpayload.mst_warrenty_status_id());
		Assert.assertEquals(jobHeadData.mst_oem_id(),createJobpayload.mst_oem_id());

	}

}
