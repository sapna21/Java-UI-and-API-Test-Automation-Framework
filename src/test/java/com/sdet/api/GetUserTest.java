
package com.sdet.api;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.apiUtils.UserAPI;
import com.sdet.config.APIConfig;

import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;


@Feature("User API") //groups related tests in Allure.
public class GetUserTest {
	
	
	private UserAPI userAPI = new UserAPI();
	
	@Test
	@Description("Verify that GET user API returns the correct user details") //explains the purpose of the test in the report.
	public void verifyGetUser() {
		
		/*
		 * System.out.println( "Class: " + this.getClass().getSimpleName() +
		 * " | Thread: " + Thread.currentThread().getName() );
		 */
		 // Given and When: Send GET request
		Response response = userAPI.getUser(1);
			
			
			// Then: Validate response
		Allure.step("Validate user response details", () -> {

		    Assert.assertEquals(response.getStatusCode(), 200,
		            "Expected HTTP status code 200");
		 // Validate response time
	      
	        Assert.assertTrue(
                    response.time() <= APIConfig.getResponseTimeThreshold(),
                    "Response time exceeded the allowed threshold. Actual: "
                            + response.time() + " ms"
            );
            

		    Assert.assertEquals(response.jsonPath().getInt("id"), 1,
		            "User ID does not match");

		    Assert.assertEquals(response.jsonPath().getString("name"),
		            "Leanne Graham", "User name does not match");

		    Assert.assertEquals(response.jsonPath().getString("username"),
		            "Bret", "Username does not match");

		    Assert.assertEquals(response.jsonPath().getString("email"),
		            "Sincere@april.biz", "Email does not match");
		});
	}
	
	
	

   
}




/*
 * @Test public void verifyGetUser() {
 * 
 * given() .when() .get("https://jsonplaceholder.typicode.com/users/1") .then()
 * .statusCode(200) .body("id", equalTo(1)) .body("name",
 * equalTo("Leanne Graham")) .body("username", equalTo("Bret")) .body("email",
 * equalTo("Sincere@april.biz")); }
 */