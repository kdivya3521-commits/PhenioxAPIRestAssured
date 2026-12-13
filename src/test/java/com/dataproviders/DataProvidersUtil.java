package com.dataproviders;

import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.api.utils.CSVReaderUtil;
import com.dataproviders.api.bean.UserBean;

public class DataProvidersUtil {
	
	@DataProvider(name="Login API Data Provider",parallel= true)
	public static Iterator<UserBean> loginAPIDataProvider() {
		
		return CSVReaderUtil.loadCSV("TestData/LoginCred.csv");
		
	}

}
