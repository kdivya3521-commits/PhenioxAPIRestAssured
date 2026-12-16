package com.api.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.api.request.models.UserDetails;

public class ExcelReaderUtil2 {
	
	private ExcelReaderUtil2() {
		
	}

	public static Iterator<UserDetails> loadExcelData(String fileName) {
		XSSFWorkbook xssfworkbook;
		XSSFSheet xssfsheet = null;
		XSSFRow headerRow;

		InputStream stream = Thread.currentThread().getContextClassLoader()
				.getResourceAsStream(fileName);

		try {
			xssfworkbook = new XSSFWorkbook(stream);
			xssfsheet = xssfworkbook.getSheet("LoginTestData");

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		headerRow = xssfsheet.getRow(0);
		int userNameIndex = -1;
		int passwordIndex = -1;

		for (Cell cells : headerRow) {
			if (cells.getStringCellValue().trim().equalsIgnoreCase("username")) {
				userNameIndex = cells.getColumnIndex();
			}
			if (cells.getStringCellValue().trim().equalsIgnoreCase("password")) {
				passwordIndex = cells.getColumnIndex();
			}

		}
		int lastrowIndex= xssfsheet.getLastRowNum();
		XSSFRow rowData;
		UserDetails userDetails ;
		ArrayList<UserDetails> userDetailsList = new ArrayList<UserDetails>();
		
		for(int rowIndex=1;rowIndex<=lastrowIndex;rowIndex++) {
			rowData = xssfsheet.getRow(rowIndex);
			userDetails = new UserDetails(rowData.getCell(userNameIndex).toString(),rowData.getCell(passwordIndex).toString());
			userDetailsList.add(userDetails);
		}
		
		return userDetailsList.iterator();
		
	}

}
