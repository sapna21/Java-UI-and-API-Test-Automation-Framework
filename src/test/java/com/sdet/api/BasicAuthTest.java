package com.sdet.api;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

import com.github.tomakehurst.wiremock.WireMockServer;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
public class BasicAuthTest {

    private WireMockServer mockServer;

    @BeforeClass
    public void setup() {

        mockServer = new WireMockServer(8089);
        mockServer.start();

        // Valid credentials
        mockServer.stubFor(
            get(urlEqualTo("/employees"))
                .atPriority(1)
                .withBasicAuth("apiuser", "secret123")
                .willReturn(
                    aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"message\":\"Access granted\"}")
                )
        );

        // Invalid or missing credentials
        mockServer.stubFor(
            get(urlEqualTo("/employees"))
                .atPriority(10)
                .willReturn(
                    aResponse().withStatus(401)
                )
        );
    }
    
    @Test
    public void verifyBasicAuthWithValidCredentials() {

		/*
		 * given() .auth() .preemptive() .basic("apiuser", "secret123")
		 */
            
		/*
		 * AuthUtils.basicAuth("apiuser", "secret123")
		 */ 
        AuthUtils.basicAuthFromEnvironment()

        .when()
            .get("http://localhost:8089/employees")

        .then()
            .statusCode(200)
            .body("message", equalTo("Access granted"));
    }
    
    @Test
    public void verifyBasicAuthWithInvalidCredentials() {

        given()
            .auth()
            .preemptive()
            .basic("wronguser", "wrongpassword")

        .when()
            .get("http://localhost:8089/employees")

        .then()
            .statusCode(401);
    }

    @AfterClass
    public void tearDown() {
        mockServer.stop();
    }
}


//WireMockServer(8089) starts our local mock server.
///employees is our practice endpoint.
//Valid credentials return HTTP 200.
//Invalid credentials return HTTP 401.
// @BeforeClass starts and configures the server.
//@AfterClass stops the server after testing.
//Why use priority? WireMock checks the valid-credentials rule first, then uses the fallback rule for other requests.
// .preemptive() It tells REST Assured to send the authentication credentials with the initial request instead of waiting for a challenge.