package com.api.utils;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.dataproviders.api.bean.UserBean;
import com.opencsv.CSVReader;
import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;

import io.qameta.allure.Step;

public class CSVReaderUtil {
	private static final Logger LOGGER = LogManager.getLogger(CSVReaderUtil.class);

	
	private CSVReaderUtil(){
		
	}
	@Step("Loading data form CSV")

	public static <T>Iterator<T> loadCSV(String pathOfCSVFile,Class<T> bean) {
		LOGGER.info("Reading the csv from the path {}",pathOfCSVFile);
		InputStream input = Thread.currentThread().getContextClassLoader().getResourceAsStream(pathOfCSVFile);
		InputStreamReader reader = new InputStreamReader(input);
		CSVReader csvReader = new CSVReader(reader);
		LOGGER.info("Converting  the csv to bean",bean);

		CsvToBean<T> csvToBean = new CsvToBeanBuilder(csvReader)
				.withType(bean)
				.withIgnoreEmptyLine(true)
				.build();
		
		List<T> List =csvToBean.parse();
		
		Iterator<T> ListIterator = List.iterator();	 
		return ListIterator;
		
	}
	

}
