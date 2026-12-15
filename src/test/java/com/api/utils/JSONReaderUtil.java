package com.api.utils;

import java.io.InputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import com.api.request.models.UserDetails;

import tools.jackson.databind.ObjectMapper;


public class JSONReaderUtil {

	public static <T> Iterator<T> loadJSON(String fileName,Class<T[]> clazz) {
		
	InputStream stream =Thread.currentThread().getContextClassLoader().getResourceAsStream(fileName);
	ObjectMapper objectMapper = new ObjectMapper();
	T[] classArray =objectMapper.readValue(stream, clazz);
	List<T> list =Arrays.asList(classArray);
	return list.iterator();
	}
}
