package com.api.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

import com.api.request.models.CreateJobPayload;
import com.api.request.models.Customer;
import com.api.request.models.CustomerAddress;
import com.api.request.models.CustomerProduct;
import com.api.request.models.Problems;
import com.github.javafaker.Faker;

public class FakerDemo2 {

	public static void main(String[] args) {
		
		Faker faker = new Faker(new Locale("en-IND"));
		
		String first_name= faker.name().firstName();
		String last_name= faker.name().lastName();
		String mobile_number= faker.numerify("9#########");
		String mobile_number_alt=faker.numerify("9#########");
		String email_id= faker.internet().emailAddress();
		String email_id_alt= faker.internet().emailAddress();
		
		
		Customer customer = new Customer(first_name, last_name, mobile_number, mobile_number_alt, email_id, email_id_alt);
		
		String flat_number =faker.numerify("5-##");
		 String apartment_name = faker.address().streetName();
		 String street_name= faker.address().streetName();
		 String landmark=faker.address().buildingNumber();
		 String area=faker.address().secondaryAddress();
		 int pincode=Integer.parseInt(faker.numerify("#####"));
		 String country =faker.address().country();
		 String state =faker.address().state();
		
		 CustomerAddress customerAddress = new CustomerAddress(flat_number, apartment_name, street_name, landmark, area, pincode, country, state);
		
		
		 String dop = DateTimeUtil.getDataTimeDaysAgo(10);
		 String serial_number =faker.numerify("##############");
		 String popurl =faker.internet().url();
		
		 CustomerProduct customerProduct = new CustomerProduct(dop, serial_number, serial_number, serial_number, popurl, 1, 1);
		
		System.out.println(customer);
		System.out.println(customerAddress);
		System.out.println(customerProduct);
		
		Random random = new Random();
		int id = random.nextInt(26)+1;
		 String remark =faker.lorem().sentence(5);
		
		Problems problems = new Problems(id, remark);
		
		List<Problems> problemList = new ArrayList<Problems>();
		problemList.add(problems);
		
		
		CreateJobPayload createJobPayload = new CreateJobPayload(0, 2, 1, 1, customer, customerAddress, customerProduct, problemList);
	}

}
