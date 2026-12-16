package com.api.utils;

import java.io.IOException;
import java.io.InputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReaderUtil {

	public static void main(String[] args) {
		XSSFWorkbook xssfworkbook;
		XSSFSheet xssfsheet;

		InputStream stream = Thread.currentThread().getContextClassLoader()
				.getResourceAsStream("TestData/LoginData.xlsx");

		try {
			xssfworkbook = new XSSFWorkbook(stream);
			xssfsheet=	xssfworkbook.getSheet("LoginTestData");
			XSSFRow row =xssfsheet.getRow(1);
			XSSFCell cell =row.getCell(0);
			System.out.println(cell);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
