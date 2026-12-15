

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
public class DeleteUserTest {

    private UserAPI userAPI = new UserAPI();

    @Test
    @Description("Verify that DELETE request deletes the user successfully")
    public void verifyDeleteUser() {
    	
        // Given and When: Send DELETE request
        Response response = userAPI.deleteUser(1);

     // Then: Validate response
        Allure.step("Validate delete user response", () -> {

            Assert.assertEquals(response.getStatusCode(), 200,
                    "Expected HTTP status code 200");
            
            // Validate response time
            Assert.assertTrue(
                    response.time() <= APIConfig.getResponseTimeThreshold(),
                    "Response time exceeded the allowed threshold. Actual: "
                            + response.time() + " ms"
            );
        });
    }
}






/*
 * @Test public void verifyDeleteUser() {
 * 
 * given()
 * 
 * .when() .delete("https://jsonplaceholder.typicode.com/users/1")
 * 
 * .then() .statusCode(200); }
 */