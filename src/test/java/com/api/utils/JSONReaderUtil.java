package com.api.utils;

import java.io.InputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.qameta.allure.Step;
import tools.jackson.databind.ObjectMapper;

public class JSONReaderUtil {
	private static final Logger LOGGER = LogManager.getLogger(JSONReaderUtil.class);
	@Step("Loading data form Json")

	public static <T> Iterator<T> loadJSON(String fileName, Class<T[]> clazz) {
		LOGGER.info("Reading the file -{}", fileName);

		InputStream stream = Thread.currentThread().getContextClassLoader().getResourceAsStream(fileName);
		ObjectMapper objectMapper = new ObjectMapper();

		T[] classArray = objectMapper.readValue(stream, clazz);

		List<T> list = Arrays.asList(classArray);
		LOGGER.info("Converting the file to POJO,");

		return list.iterator();
	}
}
