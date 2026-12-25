package com.api.filters;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

public class SensitiveDataFilter implements Filter{
	
	private static final Logger LOGGER = LogManager.getLogger(SensitiveDataFilter.class);

	@Override
	public Response filter(FilterableRequestSpecification requestSpec, FilterableResponseSpecification responseSpec,
			FilterContext ctx) {
		redactPayload(requestSpec);
		Response response =ctx.next(requestSpec, responseSpec);
		redactResponseBody(response);

		return response;
	}
   private void redactResponseBody(Response response) {
		String responseBody = response.asPrettyString();
		//responseBody = responseBody.replaceAll("\"token\"\s*:\s*\"[^\"]+\"","\"token\":\"[REDATCED]\"");
		responseBody = responseBody.replaceAll("\"token\"\\s*:\\s*\"[^\"]+\"", "\"token\":\"[REDACTED]\"");

		//System.out.println(responseBody);
		LOGGER.info("Response Payload is - {}",responseBody);

		
	} 
	//Create a Method which is going to REDACT/Hide password from the request payload
	
	public void redactPayload(FilterableRequestSpecification requestSpec) {
	String responseBody = requestSpec.getBody().toString();
	
	responseBody= responseBody.replaceAll("\"password\"\s*:\s*\"[^\"]+\"", "\"password\":\"[REDACTED]\"");
	//System.out.println(responseBody);
	LOGGER.info("Request Payload is - {}",responseBody);

	}

}
