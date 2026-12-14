package com.api.utils;

import java.util.Locale;

import com.github.javafaker.Faker;

public class FakerDemo {

	public static void main(String[] args) {
		
		Faker faker = new Faker(new Locale("en-IND"));
		String firstname= faker.name().firstName();
		String lastname= faker.name().lastName();
		System.out.println(firstname +" "+lastname );

	}

}
