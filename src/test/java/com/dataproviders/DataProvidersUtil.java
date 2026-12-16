package com.dataproviders;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.testng.annotations.DataProvider;

import com.api.request.models.CreateJobPayload;
import com.api.request.models.UserDetails;
import com.api.utils.CSVReaderUtil;
import com.api.utils.CreateJobBeanMapper;
import com.api.utils.ExcelReaderUtil2;
import com.api.utils.FakerDataGenerator;
import com.api.utils.JSONReaderUtil;
import com.dataproviders.api.bean.CreateJobBean;
import com.dataproviders.api.bean.UserBean;

public class DataProvidersUtil {
	
	@DataProvider(name="Login API Data Provider",parallel= true)
	public static Iterator<UserBean> loginAPIDataProvider() {
		
		return CSVReaderUtil.loadCSV("TestData/LoginCred.csv",UserBean.class);
		
	}
	@DataProvider(name="Create Job API Data Provider",parallel =true)
	public static Iterator<CreateJobPayload> createJOBAPIDataProvider() {
		
		Iterator<CreateJobBean> createJobBeanIterator =
				CSVReaderUtil.loadCSV("TestData/CreateJOB.csv", CreateJobBean.class);
		
		List<CreateJobPayload> payLoadList = new ArrayList<CreateJobPayload>();
		CreateJobBean tempBean;
		CreateJobPayload payload;
		while(createJobBeanIterator.hasNext()) {
			tempBean= createJobBeanIterator.next();
			payload=CreateJobBeanMapper.mapper(tempBean);
			payLoadList.add(payload);
		}
		
		return payLoadList.iterator();
		
	}
	
	@DataProvider(name="Create Job API Faker Data Provider",parallel =true)
	public static Iterator<CreateJobPayload> createJOBAPIWithFakeDataProvider() {
		String fakerCount = System.getProperty("fakerCount","10");
		int fakerCountInt = Integer.parseInt(fakerCount);
		
	Iterator<CreateJobPayload> payloaditerator=	FakerDataGenerator.generateFakeCreateJobdata(fakerCountInt);
	return payloaditerator;
	}
	
	@DataProvider(name="Login API JSON Data Provider",parallel= true)
	public static Iterator<UserDetails> loginAPIJSONDataProvider() {
		return JSONReaderUtil.loadJSON("TestData/LoginData.json",UserDetails[].class);
		
	}
	
	@DataProvider(name="CreateJob API JSON Data Provider",parallel= true)
	public static Iterator<CreateJobPayload> createJOBAPIJSONDataProvider() {
		return JSONReaderUtil.loadJSON("TestData/CreateJOBAPI.json",CreateJobPayload[].class);
		
	}
	
	@DataProvider(name="Login API Excel Data Provider",parallel= true)
	public static Iterator<UserDetails> loginAPIExcelDataProvider() {
		return ExcelReaderUtil2.loadExcelData("TestData/LoginData.xlsx");
		
	}

}
