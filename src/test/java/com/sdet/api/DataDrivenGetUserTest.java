
package com.sdet.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.apiUtils.APIDataProvider;
import com.sdet.apiUtils.AllureParameterUtils;
import com.sdet.apiUtils.UserAPI;
import com.sdet.config.APIConfig;

import io.restassured.response.Response;
import io.qameta.allure.Allure;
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
    	
    	// Display only User ID in Allure test name
    	AllureParameterUtils.showUserIdOnly(
    	        "verifyGetUserWithMultipleIds",
    	        userId,
    	        expectedStatusCode,
    	        expectedName,
    	        expectedEmail
    	);
        // When: Send GET request
        Response response = userAPI.getUser(userId);

        // Then: Validate response
        Allure.step("Validate response for user ID: " + userId, () -> {

            Assert.assertEquals(
                    response.getStatusCode(),
                    expectedStatusCode,
                    "Unexpected status code for user ID: " + userId
            );
        
	     // Validate response body for successful requests
	        if (expectedStatusCode == 200) {
	        	
	        	 Assert.assertTrue(
	                     response.time() <= APIConfig.getResponseTimeThreshold(),
	                     "Response time exceeded the allowed threshold. Actual: "
	                             + response.time() + " ms"
	             );
	
	            Assert.assertEquals(response.jsonPath().getInt("id"), userId,
	                    "Returned user ID does not match requested user ID");
	
	            Assert.assertEquals(response.jsonPath().getString("name"),expectedName,
	                    "User name should not be null");
	
	            Assert.assertEquals(response.jsonPath().getString("email"), expectedEmail,
	                    "Returned user email does not match expected email");
	        }
        
        });
    }
}
