package com.api.utils;

import java.util.Iterator;

import com.dataproviders.api.bean.CreateJobBean;

public class ExcelReaderUtil4 {
	
	private ExcelReaderUtil4() {
		
	}

	public static void main(String[] args) {
		
		Iterator<CreateJobBean> iterator =ExcelReaderUtil3.loadExcelData("TestData/PhoenixTestData.xlsx","CreateJobTestData",CreateJobBean.class);
		
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}
	}
}
