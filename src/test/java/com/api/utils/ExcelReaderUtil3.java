package com.api.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.poiji.bind.Poiji;

import io.qameta.allure.Step;

public class ExcelReaderUtil3 {
	private static final Logger LOGGER = LogManager.getLogger(ExcelReaderUtil3.class);

	private ExcelReaderUtil3() {

	}
	
	@Step("Loading data form excel")

	public static <T> Iterator<T> loadExcelData(String fileName, String sheetName, Class<T> clazz) {
		LOGGER.info("Reading the {} from the {}", sheetName, fileName);
		XSSFWorkbook xssfworkbook;
		XSSFSheet xssfsheet = null;

		InputStream stream = Thread.currentThread().getContextClassLoader().getResourceAsStream(fileName);

		try {
			xssfworkbook = new XSSFWorkbook(stream);
			xssfsheet = xssfworkbook.getSheet(sheetName);

		} catch (IOException e) {
			// TODO Auto-generated catch block
			LOGGER.info("Cannnot read the sheet {}", sheetName);
			e.printStackTrace();
		}
		LOGGER.info("Converting the sheet-{} to POJO class-{}", xssfsheet, clazz);

		List<T> dataList = Poiji.fromExcel(xssfsheet, clazz);

		return dataList.iterator();

	}

}
