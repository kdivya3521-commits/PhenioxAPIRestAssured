package com.api.utils;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AllureEnvironmentWriterFile {

	public static void createEnvironmentPropertiesFile() {
		
		Logger LOGGER  =LogManager.getLogger("AllureEnvironmentWriterFile.class");
		
		String path ="target/allure-results";
		
		File file = new File(path);
		file.mkdir();
		
		//environment.properties file
		//Create Properties file
		
		Properties prop = new Properties();
		//prop.setProperty("Name", "Divya");
		prop.setProperty("Project_Name", "Pheniox Test Automation framwork");
		prop.setProperty("Env", ConfigManager.env);
		prop.setProperty("Base_URI", ConfigManager.getProperty("BASE_URI"));
		prop.setProperty("System_OS", System.getProperty("os.name"));
		prop.setProperty("OS_Version", System.getProperty("os.version"));
		prop.setProperty("Java_Version", System.getProperty("java.version"));
		
		try {
			FileWriter fw = new FileWriter(path+"/environment.properties");
			prop.store(fw, "My Properities file");
			LOGGER.info("Created environment properties file - {}",path);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			LOGGER.error("Unable to create the properties file due to {}",e);

			e.printStackTrace();
		}
	

	}

}
