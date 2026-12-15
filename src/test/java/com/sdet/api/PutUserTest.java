
package com.sdet.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.apiUtils.UserAPI;
import com.sdet.config.APIConfig;

import io.restassured.response.Response;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

@Feature("User API")
public class PutUserTest {

    private UserAPI userAPI = new UserAPI();

    @Test
    @Description("Verify that PUT request updates the user details")
    public void verifyPutUser() {
    	 System.out.println(
    		        "GetUserTest running on: "
    		        + Thread.currentThread().getName()
    		    );


        // Given: Prepare request body
        String requestBody = "{"
                + "\"name\":\"Updated User\","
                + "\"username\":\"updateduser\","
                + "\"email\":\"updated@example.com\""
                + "}";

        // When: Send PUT request
        Response response = userAPI.putUser(1, requestBody);

       

     // Validate updated user details
        Allure.step("Validate updated user details", () -> {
        	 // Then: Validate response
            Assert.assertEquals(response.getStatusCode(), 200,
                    "Expected HTTP status code 200");
            // Validate response time
            Assert.assertTrue(
                    response.time() <= APIConfig.getResponseTimeThreshold(),
                    "Response time exceeded the allowed threshold. Actual: "
                            + response.time() + " ms"
            );

            Assert.assertEquals(response.jsonPath().getString("name"),
                    "Updated User", "Name should be updated");

            Assert.assertEquals(response.jsonPath().getString("username"),
                    "updateduser", "Username should be updated");

            Assert.assertEquals(response.jsonPath().getString("email"),
                    "updated@example.com", "Email should be updated");
        });
    }
}
