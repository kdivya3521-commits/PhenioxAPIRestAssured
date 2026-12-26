package com.api.utils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.api.request.models.CreateJobPayload;
import com.api.request.models.Customer;
import com.api.request.models.CustomerAddress;
import com.api.request.models.CustomerProduct;
import com.api.request.models.Problems;
import com.github.javafaker.Faker;

import io.qameta.allure.Step;

public class FakerDataGenerator {

	private static Faker faker = new Faker(new Locale("en-IND"));
	private final static Random random = new Random();
	private final static int MST_SERVICE_LOCATION_ID = 1;
	private final static int MST_PLATFORM_ID = 2;
	private final static int MST_WARRENTY_STATUS_ID = 1;
	private final static int MST_OEM_ID = 1;
	private final static int PRODUCT_ID = 1;
	private final static int MST_MODEL_ID = 1;
	private final static int validProblemsArrayID[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 15, 16, 17, 19, 20, 22,
			24, 26, 27, 28, 29 };
	private static final Logger LOGGER = LogManager.getLogger(FakerDataGenerator.class);

	private FakerDataGenerator() {

	}

	@Step("Generating Fake CreateJob Payload")

	public static CreateJobPayload generateFakeCreateJobdata() {
		LOGGER.info("Generating the fake data for create JOB");

		Customer customer = generateCustomerData();
		CustomerAddress customerAddress = generateCustomerAddressData();
		CustomerProduct customerProduct = generateCustomerProductData();
		List<Problems> problemsList = generateFakeProblemList();
		CreateJobPayload createJobPayload = new CreateJobPayload(MST_SERVICE_LOCATION_ID, MST_PLATFORM_ID,
				MST_WARRENTY_STATUS_ID, MST_OEM_ID, customer, customerAddress, customerProduct, problemsList);
		return createJobPayload;
	}

	@Step("Generating Fake CreateJob data")

	public static Iterator<CreateJobPayload> generateFakeCreateJobdata(int count) {
		List<CreateJobPayload> createJobPayloadList = new ArrayList<CreateJobPayload>();
		for (int i = 1; i <= count; i++) {
			Customer customer = generateCustomerData();
			CustomerAddress customerAddress = generateCustomerAddressData();
			CustomerProduct customerProduct = generateCustomerProductData();
			List<Problems> problemsList = generateFakeProblemList();
			CreateJobPayload createJobPayload = new CreateJobPayload(MST_SERVICE_LOCATION_ID, MST_PLATFORM_ID,
					MST_WARRENTY_STATUS_ID, MST_OEM_ID, customer, customerAddress, customerProduct, problemsList);
			createJobPayloadList.add(createJobPayload);
		}
		return createJobPayloadList.iterator();
	}

	@Step("Generating Fake Problem list")

	private static List<Problems> generateFakeProblemList() {
		int count = random.nextInt(3) + 1;
		int randomIndex;
		String remark;
		Problems problems;
		List<Problems> problemList = new ArrayList<Problems>();

		for (int i = 1; i <= count; i++) {
			randomIndex = random.nextInt(validProblemsArrayID.length);
			remark = faker.lorem().sentence(5);
			problems = new Problems(validProblemsArrayID[randomIndex], remark);
			problemList.add(problems);
		}
		return problemList;
	}

	@Step("Generating Fake Customer Product Data ")

	private static CustomerProduct generateCustomerProductData() {

		String dop = DateTimeUtil.getDataTimeDaysAgo(10);
		String serial_number = faker.numerify("##############");
		String popurl = faker.internet().url();

		CustomerProduct customerProduct = new CustomerProduct(dop, serial_number, serial_number, serial_number, popurl,
				PRODUCT_ID, MST_MODEL_ID);
		return customerProduct;
	}

	@Step("Generating Fake Customer Address Data")

	private static CustomerAddress generateCustomerAddressData() {

		String flat_number = faker.numerify("5-##");
		String apartment_name = faker.address().streetName();
		String street_name = faker.address().streetName();
		String landmark = faker.address().buildingNumber();
		String area = faker.address().secondaryAddress();
		int pincode = Integer.parseInt(faker.numerify("#####"));
		String country = faker.address().country();
		String state = faker.address().state();

		CustomerAddress customerAddress = new CustomerAddress(flat_number, apartment_name, street_name, landmark, area,
				pincode, country, state);
		return customerAddress;
	}

	@Step("Generating Fake Customer Data")

	private static Customer generateCustomerData() {
		String first_name = faker.name().firstName();
		String last_name = faker.name().lastName();
		String mobile_number = faker.numerify("9#########");
		String mobile_number_alt = faker.numerify("9#########");
		String email_id = faker.internet().emailAddress();
		String email_id_alt = faker.internet().emailAddress();

		Customer customer = new Customer(first_name, last_name, mobile_number, mobile_number_alt, email_id,
				email_id_alt);

		return customer;
	}

}
