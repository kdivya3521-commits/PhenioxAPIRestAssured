package com.csv.demo;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

public class CSVReaderUtility {
	
	public static void main(String[] args) {
		
		//File file = new File("/Users/divyasai/eclipse-workspace/PhenioxAPITestAutomationFramework/src/main/resources/TestData/LoginCred.csv");
		//FileReader fileReader=null;
		List<String[]> dataList = null;
		InputStream input = Thread.currentThread().getContextClassLoader().getResourceAsStream("TestData/LoginCred.csv");
		InputStreamReader reader = new InputStreamReader(input);
		CSVReader csvReader = new CSVReader(reader);
		try {
			dataList= csvReader.readAll();
		} catch (IOException | CsvException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		for(String[] data:dataList) {
			for(String row:data) {
				System.out.print(row+" ");
			}
			System.out.println("");
		}
		
	}

}
