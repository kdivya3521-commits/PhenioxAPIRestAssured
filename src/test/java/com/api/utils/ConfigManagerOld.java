package com.api.utils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigManagerOld {
	
	
	
	private static Properties properties = new Properties();
	static {
		File file = new File(System.getProperty("user.dir") + File.separator+"src"+File.separator+"test"+File.separator+"resources"+File.separator+"Config"+File.separator+"config.properties");
		FileReader fileReader;
		try {
			fileReader = new FileReader(file);
			try {
				properties.load(fileReader);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	private ConfigManagerOld() {
		
	}

	public static String getProperty(String propertyName) {

		
		return properties.getProperty(propertyName);

	}

}
