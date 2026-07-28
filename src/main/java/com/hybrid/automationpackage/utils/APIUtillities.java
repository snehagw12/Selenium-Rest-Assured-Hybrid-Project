package com.hybrid.automationpackage.utils;

	import io.restassured.http.ContentType;
	import io.restassured.response.Response;
	import static io.restassured.RestAssured.given;

	public class APIUtillities {

	    // Create user API
	    public static Response createUser(String requestBody) {
	        return given()
	                .contentType(ContentType.JSON)
	                .body(requestBody)
	                .when()
	                .post("/Account/v1/User");
	    }

	    // Generate token API
	    public static Response generateToken(String requestBody) {
	        return given()
	                .contentType(ContentType.JSON)
	                .body(requestBody)
	                .when()
	                .post("/Account/v1/GenerateToken");
	    }

	    // Extract token from response
	    public static String extractToken(Response response) {
	        return response.jsonPath().getString("token");
	    }
	}


