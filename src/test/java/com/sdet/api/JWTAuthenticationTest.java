package com.sdet.api;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static com.github.tomakehurst.wiremock.client.WireMock.equalTo;
import com.github.tomakehurst.wiremock.WireMockServer;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;



public class JWTAuthenticationTest {

    private WireMockServer mockServer;

    @BeforeClass
    public void setup() {

        mockServer = new WireMockServer(8092);
        mockServer.start();
        
        mockServer.stubFor(
        	    get(urlEqualTo("/employees"))
        	        .withHeader(
        	            "Authorization",
        	            equalTo("Bearer valid-jwt-token-123")
        	        )
        	        .willReturn(
        	            aResponse()
        	                .withStatus(200)
        	                .withHeader("Content-Type", "application/json")
        	                .withBody("{\"message\":\"JWT access granted\"}")
        	        )
        	);

        
        mockServer.stubFor(
        	    get(urlEqualTo("/employees"))
        	        .atPriority(10)
        	        .willReturn(
        	            aResponse()
        	                .withStatus(401)
        	                .withHeader("Content-Type", "application/json")
        	                .withBody("{\"message\":\"Invalid JWT\"}")
        	        )
        	);
    }
    
    
    @Test
    public void verifyValidJWT() {

		/*
		 * given() .header("Authorization", "Bearer valid-jwt-token-123")
		 */
        AuthUtils.bearerToken("valid-jwt-token-123")
        .when()
            .get("http://localhost:8092/employees")
        .then()
            .statusCode(200)
            .body("message", org.hamcrest.Matchers.equalTo("JWT access granted"));
    }
    
    
    @Test
    public void verifyInvalidJWT() {

        /*given()
            .header("Authorization", "Bearer invalid-jwt-token-456")*/
    	AuthUtils.bearerToken("invalid-jwt-token-456")
        .when()
            .get("http://localhost:8092/employees")
        .then()
            .statusCode(401);
    }
    
    @Test
    public void verifyMissingJWT() {

        given()
        .when()
            .get("http://localhost:8092/employees")
        .then()
            .statusCode(401);
    }
    
    @Test
    public void verifyExpiredJWT() {

       /* given()
            .header("Authorization", "Bearer expired-jwt-token-789")*/
    	AuthUtils.bearerToken("expired-jwt-token-789")  
        .when()
            .get("http://localhost:8092/employees")
        .then()
            .statusCode(401);
    }

    @AfterClass
    public void tearDown() {

        mockServer.stop();

    }
}