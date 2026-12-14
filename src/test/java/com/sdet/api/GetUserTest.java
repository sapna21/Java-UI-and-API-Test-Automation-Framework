
package com.sdet.api;


import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.apiUtils.UserAPI;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;


@Feature("User API") //groups related tests in Allure.
public class GetUserTest {
	
	
	private UserAPI userAPI = new UserAPI();
	
	@Test
	@Description("Verify that GET user API returns the correct user details") //explains the purpose of the test in the report.
	public void verifyGetUser() {
		
		 // Given and When: Send GET request
		Response response = userAPI.getUser(1);
			
			
			// Then: Validate response
			 Assert.assertEquals(response.getStatusCode(), 200, "Expected HTTP status code 200");

		        Assert.assertEquals(
		                response.jsonPath().getInt("id"), 1
		        );

		        Assert.assertEquals(
		                response.jsonPath().getString("name"),
		                "Leanne Graham"
		        );

		        Assert.assertEquals(
		                response.jsonPath().getString("username"),
		                "Bret"
		        );

		        Assert.assertEquals(
		                response.jsonPath().getString("email"),
		                "Sincere@april.biz"
		        );
		        
		     // Validate JSON response structure
		        response.then()
		                .assertThat()
		                .body(matchesJsonSchemaInClasspath("user-schema.json"));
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