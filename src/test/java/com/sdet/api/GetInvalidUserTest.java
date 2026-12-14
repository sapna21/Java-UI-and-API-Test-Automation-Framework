
package com.sdet.api;

import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.response.Response;
import com.sdet.apiUtils.UserAPI;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;


@Feature("User API")
public class GetInvalidUserTest {

	private UserAPI userAPI = new UserAPI();
    @Test
    @Description("Verify that GET user API returns 404 for a non-existent user")
    public void verifyInvalidUser() {

        // Given and When: Request a non-existent user
		/*
		 * Response response = given() .spec(APIBase.getRequestSpecification()) .when()
		 * .get(APIEndpoints.SINGLE_USER, 999);
		 */
        Response response = userAPI.getUser(999);

        // Then: Validate error response
        Assert.assertEquals(response.getStatusCode(), 404,
                "Expected 404 for a non-existent user");
    }
}
