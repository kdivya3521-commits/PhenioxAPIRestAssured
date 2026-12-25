package com.api.filters;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.http.Header;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

public class SensitiveDataFilter implements Filter {

	private static final Logger LOGGER = LogManager.getLogger(SensitiveDataFilter.class);

	@Override
	public Response filter(FilterableRequestSpecification requestSpec, FilterableResponseSpecification responseSpec,
			FilterContext ctx) {
		LOGGER.info("*************** REQUEST DETAILS ***************");
		LOGGER.info("Request BaseURI - {}", requestSpec.getURI());
		LOGGER.info("HTTP Method - {}", requestSpec.getMethod());
		//LOGGER.info("Request Headers are -\n{}", requestSpec.getHeaders());
		redactHeaders(requestSpec);
		
		redactPayload(requestSpec);
		Response response = ctx.next(requestSpec, responseSpec);
		redactResponseBody(response);
		LOGGER.info("*************** RESPONSE DETAILS ***************");
		LOGGER.info("Status  - {}", response.getStatusLine());
		LOGGER.info("Response Time - {}", response.timeIn(TimeUnit.MILLISECONDS));
		LOGGER.info("Response Headers are - \n{}", response.getHeaders());

		redactPayload(requestSpec);

		return response;
	}

	private void redactHeaders(FilterableRequestSpecification requestSpec) {
		List<Header> headerList =requestSpec.getHeaders().asList();
		
		for(Header header :headerList) {
			if(header.getName().equalsIgnoreCase("Authorization")) {
				LOGGER.info("Header {} : {}",header.getName(),"\"[REDACTED]\"");
			}else {
				LOGGER.info("Header {} : {}",header.getName(),header.getValue());

			}
		}
		
		
	}

	private void redactResponseBody(Response response) {
		String responseBody = response.asPrettyString();
		// responseBody =
		// responseBody.replaceAll("\"token\"\s*:\s*\"[^\"]+\"","\"token\":\"[REDATCED]\"");
		responseBody = responseBody.replaceAll("\"token\"\\s*:\\s*\"[^\"]+\"", "\"token\":\"[REDACTED]\"");

		// System.out.println(responseBody);
		LOGGER.info("Response Payload is - \n{}", responseBody);

	}
	// Create a Method which is going to REDACT/Hide password from the request
	// payload

	public void redactPayload(FilterableRequestSpecification requestSpec) {

		if (requestSpec.getBody() != null) {
			String responseBody = requestSpec.getBody().toString();

			responseBody = responseBody.replaceAll("\"password\"\s*:\s*\"[^\"]+\"", "\"password\":\"[REDACTED]\"");
			// System.out.println(responseBody);
			LOGGER.info("Request Payload is - \n{}", responseBody);
		}
	}

}
