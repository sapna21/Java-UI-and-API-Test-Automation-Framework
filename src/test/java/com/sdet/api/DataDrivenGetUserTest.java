
package com.sdet.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.apiUtils.UserAPI;
import com.sdet.apiUtils.APIDataProvider;

import io.restassured.response.Response;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;

@Feature("Data Driven API Testing")
public class DataDrivenGetUserTest {

    private UserAPI userAPI = new UserAPI();

    @Test(dataProvider = "userIds", dataProviderClass = APIDataProvider.class)
    @Description("Verify GET user API with multiple user IDs and expected names and emails")
    
    public void verifyGetUserWithMultipleIds(
    		int userId,
    		int expectedStatusCode,
    		String expectedName,
    		String expectedEmail) {

        // When: Send GET request
        Response response = userAPI.getUser(userId);

        // Then: Validate expected status
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode,
                "Unexpected status code for user ID: " + userId);
        
	     // Validate response body for successful requests
	        if (expectedStatusCode == 200) {
	
	            Assert.assertEquals(response.jsonPath().getInt("id"), userId,
	                    "Returned user ID does not match requested user ID");
	
	            Assert.assertEquals(response.jsonPath().getString("name"),expectedName,
	                    "User name should not be null");
	
	            Assert.assertEquals(response.jsonPath().getString("email"), expectedEmail,
	                    "Returned user email does not match expected email");
	        }
    }
}
