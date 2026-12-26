package com.api.tests;

import org.hamcrest.Matchers;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.constants.Role;
import com.api.services.MasterService;
import com.api.utils.SpecUtil;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.module.jsv.JsonSchemaValidator;
@Listeners(com.listeners.APITestListener.class)
@Epic("Master Service")
@Feature("Master Structure")
public class MasterAPITest {
	private MasterService masterService;

	@BeforeMethod(description = "Creating the Master service instance")
	public void setup() {
		masterService = new MasterService();
	}
	@Story("Master API Test")
	@Description("Verifying the Master API giving correct response")
	@Severity(SeverityLevel.BLOCKER)
	@Test(description = "Verifying the Master API giving correct response", groups = { "api", "regression", "smoke" })
	public void masterAPITest() {
		masterService.masterDetails(Role.FD).then().spec(SpecUtil.responseSpec_OK())
				.body("message", Matchers.equalTo("Success")).body("data", Matchers.notNullValue())
				.body("data", Matchers.hasKey("mst_oem")).body("data", Matchers.hasKey("mst_model"))
				.body("$", Matchers.hasKey("message")).body("data.mst_oem.size()", Matchers.greaterThan(0))
				.body("data.mst_model.size()", Matchers.greaterThan(0))
				.body("data.mst_oem.id", Matchers.everyItem(Matchers.notNullValue()))
				.body("data.mst_oem.name", Matchers.everyItem(Matchers.notNullValue()))
				.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("Response-Schema/MasterAPIResponseShema.json"));

	}
	@Story("Master API Test")
	@Description("Verifying if Master API is giving status code for invalid token")
	@Severity(SeverityLevel.BLOCKER)
	@Test(description = "Verifying if Master API is giving status code for invalid token", groups = { "api",
			"regression", "smoke" })
	public void masterAPIInvalidToken() {
		masterService.masterDetailsNoAuthToken().then().spec(SpecUtil.responseSpec_TEXT(401));

	}

}
