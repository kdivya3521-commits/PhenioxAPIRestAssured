package com.api.utils;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.List;

import com.dataproviders.api.bean.UserBean;
import com.opencsv.CSVReader;
import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;

public class CSVReaderUtil {
	
	private CSVReaderUtil(){
		
	}
	
	public static <T>Iterator<T> loadCSV(String pathOfCSVFile,Class<T> bean) {
		
		InputStream input = Thread.currentThread().getContextClassLoader().getResourceAsStream(pathOfCSVFile);
		InputStreamReader reader = new InputStreamReader(input);
		CSVReader csvReader = new CSVReader(reader);
		
		CsvToBean<T> csvToBean = new CsvToBeanBuilder(csvReader)
				.withType(bean)
				.withIgnoreEmptyLine(true)
				.build();
		
		List<T> List =csvToBean.parse();
		
		Iterator<T> ListIterator = List.iterator();	 
		return ListIterator;
		
	}
	

}
