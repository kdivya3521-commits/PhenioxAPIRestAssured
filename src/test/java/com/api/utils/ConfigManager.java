package com.api.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.qameta.allure.Step;

public class ConfigManager {
	
	private static Properties properties = new Properties();
	private static String path ;
	
	public static String env;
	private static final Logger LOGGER = LogManager.getLogger(ConfigManager.class);
	static {
		LOGGER.info("Reading env value passed from terminal");
		if(System.getProperty("env")==null) {
			LOGGER.info("Env variable is not set... using QA as the env");
		}
		env = System.getProperty("env","qa"); //(env,qa)if we don't pass any values in terminal it will take qa
			LOGGER.info("Running the tests in env{}",env);
		env = env.toLowerCase().trim();
		switch (env) {
		case "dev" -> path = "Config/config.dev.properties";

		case "qa" -> path = "Config/config.qa.properties";

		case "uat" -> path = "Config/config.uat.properties";

		default -> path = "Config/config.qa.properties";

		}
		LOGGER.info("Reading the properties file form {}",path);

		InputStream input =Thread.currentThread().getContextClassLoader().getResourceAsStream(path);
		if(input ==null) {
			LOGGER.error("Couldn't find  the properties file form {}",path);

			throw new RuntimeException("Cannot find the file at the path"+path);

		}
		try {
			properties.load(input);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			LOGGER.error("error loading the properties file form {}",path);

			e.printStackTrace();
		}
	}
	private ConfigManager() {
		
	}
	@Step("Getting the property value fron the Config file")
	public static String getProperty(String propertyName) {
		return properties.getProperty(propertyName);
	}

}
