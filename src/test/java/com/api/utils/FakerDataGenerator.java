package com.api.utils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;

import com.api.request.models.CreateJobPayload;
import com.api.request.models.Customer;
import com.api.request.models.CustomerAddress;
import com.api.request.models.CustomerProduct;
import com.api.request.models.Problems;
import com.github.javafaker.Faker;

public class FakerDataGenerator {

	private static Faker faker = new Faker(new Locale("en-IND"));
	private final static Random random = new Random();
	private final static int MST_SERVICE_LOCATION_ID = 1;
	private final static int MST_PLATFORM_ID = 2;
	private final static int MST_WARRENTY_STATUS_ID = 1;
	private final static int MST_OEM_ID = 1;
	private final static int PRODUCT_ID = 1;
	private final static int MST_MODEL_ID = 1;

	private FakerDataGenerator() {

	}

	public static CreateJobPayload generateFakeCreateJobdata() {
		Customer customer = generateCustomerData();
		CustomerAddress customerAddress = generateCustomerAddressData();
		CustomerProduct customerProduct = generateCustomerProductData();
		List<Problems> problemsList = generateFakeProblemList();
		CreateJobPayload createJobPayload = new CreateJobPayload(MST_SERVICE_LOCATION_ID, MST_PLATFORM_ID,
				MST_WARRENTY_STATUS_ID, MST_OEM_ID, customer, customerAddress, customerProduct, problemsList);
		return createJobPayload;
	}
	public static Iterator<CreateJobPayload> generateFakeCreateJobdata(int count) {
		List<CreateJobPayload> createJobPayloadList = new ArrayList<CreateJobPayload>();
		for(int i=1;i<=count;i++) {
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

	private static List<Problems> generateFakeProblemList() {
		int id = random.nextInt(26) + 1;
		String remark = faker.lorem().sentence(5);
		Problems problems = new Problems(id, remark);
		List<Problems> problemList = new ArrayList<Problems>();
		problemList.add(problems);
		return problemList;
	}

	private static CustomerProduct generateCustomerProductData() {

		String dop = DateTimeUtil.getDataTimeDaysAgo(10);
		String serial_number = faker.numerify("##############");
		String popurl = faker.internet().url();

		CustomerProduct customerProduct = new CustomerProduct(dop, serial_number, serial_number, serial_number, popurl,
				PRODUCT_ID, MST_MODEL_ID);
		return customerProduct;
	}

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
