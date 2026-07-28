package com.hybrid.automation.testsAPI;

import org.testng.annotations.Test;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONObject;
import com.hybrid.automationpackage.base.BaseTestAPI;
import static io.restassured.RestAssured.given;
import java.util.UUID;

public class AccountTest extends BaseTestAPI {

	// Logger for execution details and debugging
	private static final Logger logger = LogManager.getLogger(AccountTest.class);

	// Username shared between tests
	String username;

	@Test(priority = 1, groups = "api")
	public void createUser() {

		logger.info("===== Starting Create User API Test =====");

		// Generate a unique username to avoid conflicts
		username = "user_" + UUID.randomUUID().toString().substring(0, 8);
		logger.info("Generated username: {}", username);

		// Prepare request body
		JSONObject requestBody = new JSONObject();
		requestBody.put("userName", username);
		requestBody.put("password", "Test@12345");

		logger.debug("Create User Request Body: {}", requestBody);

		// Send POST request to create user and capture response
		Response response = given().contentType(ContentType.JSON).body(requestBody.toString()).when()
				.post("/Account/v1/User");

		// Assertions

		// Verify that user creation is successful
		// API should return HTTP 201 (Created)
		Assert.assertEquals(response.statusCode(), 201, "Status code mismatch");

		logger.info("User created successfully with username: {}", username);
		logger.info("===== Create User API Test Completed =====");
	}

	/**
	 * Test Case: Generate authentication token Depends on: createUser() Expected
	 * Result: - API should return HTTP 200 - Token should be generated successfully
	 */
	@Test(priority = 2, dependsOnMethods = "createUser", groups = "api")
	public void generateToken() {

		logger.info("===== Starting Generate Token API Test =====");
		logger.info("Generating token for username: {}", username);

		// Prepare request body using previously created user
		JSONObject requestBody = new JSONObject();
		requestBody.put("userName", username);
		requestBody.put("password", "Test@12345");

		logger.debug("Generate Token Request Body: {}", requestBody);

		// Send POST request to generate token and capture response
		Response response = given().contentType(ContentType.JSON).body(requestBody.toString()).when()
				.post("/Account/v1/GenerateToken");

		logger.info("Response Status Code: {}", response.statusCode());
		logger.debug("Generate Token Response Body: {}", response.asString());

		// Assertions

		// Verify that token generation request is successful
		// API should return HTTP 200 (OK)
		Assert.assertEquals(response.statusCode(), 200, "Status code mismatch");

		// Verify success message in response
		String resultMessage = response.jsonPath().getString("result");
		Assert.assertEquals(resultMessage, "User authorized successfully.", "Authorization message mismatch");

		// Verify token is returned and valid
		// First check: token should not be null
		// Second check: token should not be empty
		String token = response.jsonPath().getString("token");
		Assert.assertNotNull(token, "Token is null");
		Assert.assertTrue(token.length() > 0, "Token is empty");

		// Log token details for debugging/reporting
		logger.info("Token generated successfully for user: {}", username);
		logger.info("Token: {}", token);
		logger.info("===== Generate Token API Test Completed =====");
	}
}
