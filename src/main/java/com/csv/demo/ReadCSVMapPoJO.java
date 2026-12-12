package com.csv.demo;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

import com.opencsv.CSVReader;
import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;

public class ReadCSVMapPoJO {
	
	public  static void main(String[] agrs) {
		
		InputStream input = Thread.currentThread().getContextClassLoader().getResourceAsStream("TestData/LoginCred.csv");
		InputStreamReader reader = new InputStreamReader(input);
		CSVReader csvReader = new CSVReader(reader);
		
		CsvToBean<UserPojo> csvToBean = new CsvToBeanBuilder(csvReader)
				.withType(UserPojo.class)
				.withIgnoreEmptyLine(true)
				.build();
		
	    List<UserPojo> userLsit =csvToBean.parse();
	    System.out.println(userLsit);
		
	}

}
