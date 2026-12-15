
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
public class UpdateUserTest {
	
    private UserAPI userAPI = new UserAPI();

    @Test
    @Description("Verify that PATCH request updates the user's email")
    public void verifyUpdateUser() {

        // Given: Prepare request body
        String requestBody = "{"
                + "\"email\":\"updated@example.com\""
                + "}";

        // When: Send PATCH request
        Response response = userAPI.patchUser(1, requestBody);

       

        Allure.step("Validate updated user response", () -> {
        	
        	 // Then: Validate response
            Assert.assertEquals(response.getStatusCode(), 200,
                    "Expected HTTP status code 200");
            // Validate response time
            Assert.assertTrue(
                    response.time() <= APIConfig.getResponseTimeThreshold(),
                    "Response time exceeded the allowed threshold. Actual: "
                            + response.time() + " ms"
            );

            Assert.assertEquals(
                    response.jsonPath().getString("email"),
                    "updated@example.com",
                    "Email should be updated successfully"
            );
        });
    }
}




/*
 * @Test public void verifyUpdateUser() {
 * 
 * String requestBody = "{" + "\"email\":\"updated@example.com\"" + "}";
 * 
 * given() .header("Content-Type", "application/json") .body(requestBody)
 * 
 * .when() .patch("https://jsonplaceholder.typicode.com/users/1")
 * 
 * .then() .statusCode(200) .body("email", equalTo("updated@example.com")); }
 */