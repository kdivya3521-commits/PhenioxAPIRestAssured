package com.api.services;

import static io.restassured.RestAssured.given;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.api.constants.Role;
import com.api.request.models.CreateJobPayload;
import com.api.utils.SpecUtil;

import io.qameta.allure.Step;
import io.restassured.response.Response;

public class CreateJobService {
	private static final String CREATE_JOB_ENDPOINT ="/job/create";
	private static final String SEARCH_JOB_ENDPOINT ="/job/search";
	private static final Logger LOGGER = LogManager.getLogger(CreateJobService.class);
	
	@Step("Creating Inwarrenty Job with Create Job API")
	public Response CreateJob(Role role,CreateJobPayload createJobpayload) {
		
		LOGGER.info("Making Create Job request for the role {} with Payload {}",role,createJobpayload);
		return given().spec(SpecUtil.requestSpec(Role.FD, createJobpayload))
		.when().post(CREATE_JOB_ENDPOINT);
	}
	@Step("Making Search API Request")
	public Response SearchJob(Role role,Object payload) {
		LOGGER.info("Making Create Job request for the role {} with Payload {}",role,payload);

		return given().spec(SpecUtil.requestSpec(Role.FD, payload))
				.when().post(SEARCH_JOB_ENDPOINT);
	}

}
