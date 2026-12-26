package com.listeners;

import java.util.Arrays;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.api.utils.AllureEnvironmentWriterFile;

public class APITestListener implements ITestListener{
	
	private static final Logger LOGGER = LogManager.getLogger(APITestListener.class);
	
	public void onTestStart(ITestResult result) {
		LOGGER.info("***********************************************************");
		LOGGER.info("=========Start of the Test - {}=========",result.getName());
		LOGGER.info("=========Test Class -{}=========",result.getMethod().getTestClass());
		LOGGER.info("=========Test Description -{}=========",result.getMethod().getDescription());
		LOGGER.info("=========Test Groups -{}=========",Arrays.toString(result.getMethod().getGroups()));
		LOGGER.info("***********************************************************");

	  }
	public void onTestSuccess(ITestResult result) {
		
		LOGGER.info("===Test Passed={}",result.getName());
		LOGGER.info("===Test Duration={}",(result.getEndMillis()-result.getStartMillis()));

	  }
	
	public void onTestFailure(ITestResult result) {
		
		LOGGER.error("{}===Test Failed",result.getName());
		LOGGER.error("Error Message",result.getThrowable().getMessage());
		LOGGER.error(result.getThrowable());
	  }
	public void onTestSkipped(ITestResult result) {
		
		LOGGER.info("{}===Test Skipeed",result.getName());
		LOGGER.error(result.getThrowable());
		
	  }
	public void onStart(ITestContext context) {
		LOGGER.info("*******Starting Phoenix Framwork*******");
		AllureEnvironmentWriterFile.createEnvironmentPropertiesFile();
	  }

	  
	public void onFinish(ITestContext context) {
		LOGGER.info("*******Finish*******");
	  }
	

}
