package com.sdet.api;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static com.github.tomakehurst.wiremock.client.WireMock.equalTo;
import com.github.tomakehurst.wiremock.WireMockServer;

import org.testng.annotations.BeforeClass;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import io.restassured.response.Response;
public class BearerTokenAuthTest {

    private WireMockServer mockServer;

    @BeforeClass
    public void setup() {

        mockServer = new WireMockServer(8090);
        mockServer.start();

        // Valid token
        mockServer.stubFor(
            get(urlEqualTo("/employees"))
                .atPriority(1)
                .withHeader("Authorization", equalTo("Bearer valid-token-123"))
                .willReturn(
                    aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"message\":\"Access granted\"}")
                )
        );

        // Invalid or missing token
        mockServer.stubFor(
            get(urlEqualTo("/employees"))
                .atPriority(10)
                .willReturn(
                    aResponse().withStatus(401)
                )
        );
    }
    
    
    @Test
    public void verifyBearerTokenWithValidToken() {

        /*given()
            .header("Authorization", "Bearer valid-token-123")*/
    	
    	
    	AuthUtils.bearerToken("valid-token-123")
    	
        .when()
            .get("http://localhost:8090/employees")

        .then()
            .statusCode(200)
            .body("message", org.hamcrest.Matchers.equalTo("Access granted"));
    }
    
    
    @Test
    public void verifyBearerTokenWithInvalidToken() {

        Response response = given()
            .header("Authorization", "Bearer invalid-token-456")

        .when()
            .get("http://localhost:8090/employees");
        System.out.println(response.getStatusCode());

        Assert.assertEquals(response.getStatusCode(), 401);
    }

    @AfterClass
    public void tearDown() {
        mockServer.stop();
    }
}