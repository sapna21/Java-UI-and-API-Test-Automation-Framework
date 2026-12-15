package com.sdet.api;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import com.github.tomakehurst.wiremock.WireMockServer;

import org.testng.annotations.BeforeClass;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class OAuth2ClientCredentialsTest {

    private WireMockServer mockServer;

    @BeforeClass
    public void setup() {

        mockServer = new WireMockServer(8091);
        mockServer.start();
        
        mockServer.stubFor(
        	    post(urlEqualTo("/oauth/token"))
        	        .withBasicAuth("client-app", "client-secret")
        	        .withFormParam("grant_type",  com.github.tomakehurst.wiremock.client.WireMock.equalTo("client_credentials"))
        	        .willReturn(
        	            aResponse()
        	                .withStatus(200)
        	                .withHeader("Content-Type", "application/json")
        	                .withBody(
        	                    "{\"access_token\":\"mock-access-token-123\","
        	                    + "\"token_type\":\"Bearer\","
        	                    + "\"expires_in\":3600}"
        	                )
        	        )
        	);
        
        
        mockServer.stubFor(
        	    get(urlEqualTo("/employees"))
        	    .withHeader(
        	    	    "Authorization",
        	    	    com.github.tomakehurst.wiremock.client.WireMock.equalTo(
        	    	        "Bearer mock-access-token-123"
        	    	    )
        	    	)
        	        .willReturn(
        	            aResponse()
        	                .withStatus(200)
        	                .withHeader("Content-Type", "application/json")
        	                .withBody("{\"message\":\"Access granted\"}")
        	        )
        	);
        
        mockServer.stubFor(
        	    get(urlEqualTo("/employees"))
        	        .atPriority(10)
        	        .willReturn(
        	            aResponse()
        	                .withStatus(401)
        	                .withHeader("Content-Type", "application/json")
        	                .withBody("{\"message\":\"Unauthorized\"}")
        	        )
        	);
        

    }
    
    
    @Test
    public void verifyOAuth2ClientCredentials() {

        // Step 1: Request access token
        String accessToken =
            given()
                .auth()
                .preemptive()
                .basic("client-app", "client-secret")
                .contentType("application/x-www-form-urlencoded")
                .formParam("grant_type", "client_credentials")
            .when()
                .post("http://localhost:8091/oauth/token")
            .then()
                .statusCode(200)
                .extract()
                .path("access_token");
        
        Assert.assertNotNull(accessToken, "Access token should not be null");
        Assert.assertFalse(accessToken.isBlank(), "Access token should not be empty");
        // Step 2: Use access token to access protected API
      /*  given()
            .header("Authorization", "Bearer " + accessToken)*/
            
        AuthUtils.oauth2(accessToken) 
        .when()
            .get("http://localhost:8091/employees")
        .then()
            .statusCode(200)
            .body("message", equalTo("Access granted"));
    }
    
    @Test
    public void verifyOAuth2WithInvalidToken() {

      /*  given()
            .header("Authorization", "Bearer invalid-token-456")*/
    	
    	 AuthUtils.oauth2("invalid-token-456") 
        .when()
            .get("http://localhost:8091/employees")
        .then()
            .statusCode(401);
    }
    

    @AfterClass
    public void tearDown() {

        mockServer.stop();

    }
}