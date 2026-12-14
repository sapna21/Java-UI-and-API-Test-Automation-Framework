package com.sdet.api;

import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.given;

import com.sdet.config.EnvironmentConfig;



public class AuthUtils {
	
	
	//BearerToken

    public static RequestSpecification bearerToken(String token) {

        return given()
                .header("Authorization", "Bearer " + token);
    }

    
    //ApiKey
    public static RequestSpecification apiKey(String key) {

        return given()
                .header("x-api-key", key);
    }
    
    //BasicAuth
    public static RequestSpecification basicAuth(String username, String password) {

        return given()
                .auth()//configures authentication.
                .preemptive() //sends credentials with the initial request.
                .basic(username, password);
    }
    
    //BasicAuth from environment variable
    public static RequestSpecification basicAuthFromEnvironment() {

        String username = EnvironmentConfig.getAPIUsername();
        String password = EnvironmentConfig.getAPIPassword();
        
        if (username == null || password == null) {
            throw new IllegalStateException(
                "API username or password environment variable is missing."
            );
        }

        return given()
                .auth()
                .preemptive()
                .basic(username, password);
        
        
    }
    
    
    
    
    //Oauth2
    public static RequestSpecification oauth2(String accessToken) {

        return given()
                .auth()
                .oauth2(accessToken);
    }
    
    
    
}
