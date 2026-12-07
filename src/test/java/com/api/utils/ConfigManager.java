package com.api.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {
	
	private static Properties properties = new Properties();
	private static String path ;
	
	private static String env;
	static {
		
		env = System.getProperty("env","qa"); //(env,qa)if we don't pass any values in terminal it will take qa
		env = env.toLowerCase().trim();
		switch (env) {
		case "dev" -> path = "Config/config.dev.properties";

		case "qa" -> path = "Config/config.qa.properties";

		case "uat" -> path = "Config/config.uat.properties";

		default -> path = "Config/config.qa.properties";

		}

		InputStream input =Thread.currentThread().getContextClassLoader().getResourceAsStream(path);
		if(input ==null) {
			throw new RuntimeException("Cannot find the file at the path"+path);
		}
		try {
			properties.load(input);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	private ConfigManager() {
		
	}
	
	public static String getProperty(String propertyName) {
		return properties.getProperty(propertyName);
	}

}
