package com.api.tests;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.api.constants.Role;
import com.api.pojos.CreateJobPayload;
import com.api.pojos.Customer;
import com.api.pojos.CustomerAddress;
import com.api.pojos.CustomerProduct;
import com.api.pojos.Problems;
import com.api.utils.AuthTokenProvider;
import com.api.utils.ConfigManager;
import com.api.utils.SpecUtil;

import io.restassured.http.ContentType;

public class CreateJOBAPITest {
	
	@Test
	public void createJOBAPITest() {
		
		Customer customer = new Customer("Divyasai", "Kandiboina", "7780646703", "7789456789", "k.divya4521@gmail.com", "k.divya2521@gmail.com");
		CustomerAddress  customeraddrss= new CustomerAddress("Sri sai nagar", "Madhapur", "Ayyapa society", "hyderabad", "telanaganga", 534260, "hyderabad", "India");
		CustomerProduct customerproduct = new CustomerProduct("2025-04-06T18:30:00.000Z", "22696636669557", "22696636669557", "22696636669557", "2025-04-06T18:30:00.000Z", 1, 1);
		Problems problems = new Problems(1, "Battery Issue");
		Problems[] problemArray = new Problems[1];
		problemArray[0]=problems;
		CreateJobPayload createJobpayload = new CreateJobPayload(0, 2, 1, 1, customer, customeraddrss, customerproduct, problemArray);
		
		
		given().spec(SpecUtil.requestSpec(Role.FD, createJobpayload))
		.when().post("/job/create")
		.then().spec(SpecUtil.responseSpec_OK());
		
	}

}
