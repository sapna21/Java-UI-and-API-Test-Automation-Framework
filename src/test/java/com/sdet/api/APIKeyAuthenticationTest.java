package com.sdet.api;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static com.github.tomakehurst.wiremock.client.WireMock.equalTo;

import com.github.tomakehurst.wiremock.WireMockServer;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;



public class APIKeyAuthenticationTest {

    private WireMockServer mockServer;

    @BeforeClass
    public void setup() {

        mockServer = new WireMockServer(8093);
        mockServer.start();
        
        mockServer.stubFor(
        	    get(urlEqualTo("/employees"))
        	        .withHeader(
        	            "x-api-key",
        	            equalTo("valid-api-key-123")
        	        )
        	        .willReturn(
        	            aResponse()
        	                .withStatus(200)
        	                .withHeader("Content-Type", "application/json")
        	                .withBody("{\"message\":\"API Key access granted\"}")
        	        )
        	);
        
        mockServer.stubFor(
        	    get(urlEqualTo("/employees"))
        	        .atPriority(10)
        	        .willReturn(
        	            aResponse()
        	                .withStatus(401)
        	                .withHeader("Content-Type", "application/json")
        	                .withBody("{\"message\":\"Invalid API Key\"}")
        	        )
        	);

    }
    
    
    @Test
    public void verifyValidAPIKey() {

		/*
		 * given() .header("x-api-key", "valid-api-key-123")
		 */
            
        AuthUtils.apiKey("valid-api-key-123")
        .when()
            .get("http://localhost:8093/employees")
        .then()
            .statusCode(200)
            .body("message", org.hamcrest.Matchers.equalTo("API Key access granted"));
    }
    
    @Test
    public void verifyInvalidAPIKey() {

		/*
		 * given() .header("x-api-key", "invalid-api-key-456")
		 */
         AuthUtils.apiKey("invalid-api-key-456")
        .when()
            .get("http://localhost:8093/employees")
        .then()
            .statusCode(401);
    }
    
    @Test
    public void verifyMissingAPIKey() {

        given()
        .when()
            .get("http://localhost:8093/employees")
        .then()
            .statusCode(401);
    }

    @AfterClass
    public void tearDown() {

        mockServer.stop();

    }
}