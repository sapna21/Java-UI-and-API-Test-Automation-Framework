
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
public class CreateUserTest {

    private UserAPI userAPI = new UserAPI();

    @Test
    @Description("Verify that POST request creates a new user successfully")
    public void verifyCreateUser() {
    	 
		/*
		 * System.out.println( "Class: " + this.getClass().getSimpleName() +
		 * " | Thread: " + Thread.currentThread().getName() );
		 */
        // Given: Prepare request body
        String requestBody = "{"
                + "\"name\":\"Sapna\","
                + "\"username\":\"sdetuser\","
                + "\"email\":\"sdetuser@example.com\""
                + "}";

        // When: Send POST request
        Response response = userAPI.createUser(requestBody);

        
     // Validate response details
        Allure.step("Validate created user response", () -> {

          
            
         // Then: Validate response
        	
            Assert.assertEquals(response.statusCode(), 201,
                    "Expected HTTP status code 201");
            
            // Extract generated user ID
            
            int userId = response.jsonPath().getInt("id");
           // System.out.println("Created User ID: " + userId);
            Assert.assertTrue(userId > 0,
                    "Generated user ID should be positive");
            
            // Validate response time
            Assert.assertTrue(
                    response.time() <= APIConfig.getResponseTimeThreshold(),
                    "Response time exceeded the allowed threshold. Actual: "
                            + response.time() + " ms"
            );
            
            Assert.assertEquals(response.jsonPath().getString("name"),
                    "Sapna", "Created user name does not match");

            Assert.assertEquals(response.jsonPath().getString("username"),
                    "sdetuser", "Created username does not match");

            Assert.assertEquals(response.jsonPath().getString("email"),
                    "sdetuser@example.com",
                    "Created email does not match");
        });
    }
}




//response stores the API response.
//jsonPath() reads JSON response data.
//getInt("id") extracts the ID as an integer.
//userId stores that extracted value.



/*
 * @Test public void verifyCreateUser() {
 * 
 * String requestBody = "{" + "\"name\":\"Sapna\"," +
 * "\"username\":\"sdetuser\"," + "\"email\":\"sdetuser@example.com\"" + "}";
 * 
 * Response response = given() .header("Content-Type", "application/json")
 * .body(requestBody)
 * 
 * .when() .post("https://jsonplaceholder.typicode.com/users");
 * 
 * int userId = response.jsonPath().getInt("id");
 * 
 * System.out.println("Created User ID: " + userId);
 * Assert.assertEquals(response.statusCode(), 201); Assert.assertTrue(userId >
 * 0);
 * 
 * 
 * 
 * 
 * }
 */