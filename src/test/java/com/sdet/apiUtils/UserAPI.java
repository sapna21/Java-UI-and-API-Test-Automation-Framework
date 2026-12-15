package com.sdet.apiUtils;

import io.restassured.response.Response;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;

import static io.restassured.RestAssured.given;

import com.sdet.api.APIBase;
import com.sdet.api.APIEndpoints;


public class UserAPI {

	//GET User
    @Step("Send GET request for user ID {userId}")
    public Response getUser(int userId) {

    	attachRequest("GET", APIEndpoints.SINGLE_USER.replace("{id}", String.valueOf(userId)), null);
    	 Response response = given() // Given: Prepare the request
                .spec(APIBase.getRequestSpecification())
                .when()  
                // When: Send GET request
                .get(APIEndpoints.SINGLE_USER, userId);
        
    	 attachResponse("GET", response);
	
	        return response;
    
    }
    
    //Create User
    @Step("Send POST request to create a user")
    public Response createUser(String requestBody) {
    	
    	attachRequest("POST", APIEndpoints.USERS, requestBody);

        Response response = given()
                .spec(APIBase.getRequestSpecification())
                .body(requestBody)
                .when()
                .post(APIEndpoints.USERS);

        attachResponse("POST", response);

        return response;
    }
    
    //patch User
    @Step("Send PATCH request for user ID {userId}")
    public Response patchUser(int userId, String requestBody) {

    	attachRequest("PATCH", APIEndpoints.SINGLE_USER.replace("{id}", String.valueOf(userId)), requestBody);
        Response response = given()
                .spec(APIBase.getRequestSpecification())
                .body(requestBody)
                .when()
                .patch(APIEndpoints.SINGLE_USER, userId);

        attachResponse("PATCH", response);

        return response;
    }
    
 // PUT User
    @Step("Send PUT request for user ID {userId}")
    public Response putUser(int userId, String requestBody) {

    	attachRequest("PUT", APIEndpoints.SINGLE_USER.replace("{id}", String.valueOf(userId)), requestBody);
        Response response = given()
                .spec(APIBase.getRequestSpecification())
                .body(requestBody)
                .when()
                .put(APIEndpoints.SINGLE_USER, userId);

        attachResponse("PUT", response);

        return response;
    }
    
    
    //delete User
    @Step("Send DELETE request for user ID {userId}")
    public Response deleteUser(int userId) {

    	attachRequest("DELETE", APIEndpoints.SINGLE_USER.replace("{id}", String.valueOf(userId)), null);
        Response response = given()
                .spec(APIBase.getRequestSpecification())
                .when()
                .delete(APIEndpoints.SINGLE_USER, userId);

        attachResponse("DELETE", response);

        return response;
    }
    
    
    private void attachResponse(String method, Response response) {
    	

        if (APIExtentReport.getTest() != null) {
            APIExtentReport.getTest().info(
                    "<b>API Response</b><br>" +
                    "Status Code: " + response.getStatusCode() +
                    "<br>Response Body:<br><pre>" +
                    response.asPrettyString() +
                    "</pre>"
            );
        }
		 

        Allure.addAttachment(     //attaches the response body to that step.
                method + " Response Details",
                "text/plain",
                "Status Code: " + response.getStatusCode()
                        + "\nResponse Body:\n" + response.asPrettyString()    //formats the JSON so it's readable.
        );
    }
    
    private void attachRequest(String method, String endpoint, String requestBody) {

        String details = "HTTP Method: " + method
                + "\nEndpoint: " + endpoint;

        if (requestBody != null) {
            details += "\nRequest Body:\n" + requestBody;
        }

        Allure.addAttachment(
                method + " Request Details",
                "text/plain",
                details
        );
        
		
		  if (APIExtentReport.getTest() != null) {
			  APIExtentReport.getTest().info(
		  "<b>API Request</b><br>" + details 
		  );
			  }
		 
    }
}