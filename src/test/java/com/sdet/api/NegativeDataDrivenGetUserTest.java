package com.sdet.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.apiUtils.APIDataProvider;
import com.sdet.apiUtils.AllureParameterUtils;
import com.sdet.apiUtils.UserAPI;

import io.restassured.response.Response;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

@Feature("Negative Data Driven API Testing")
public class NegativeDataDrivenGetUserTest {

    private UserAPI userAPI = new UserAPI();

    @Test(dataProvider = "negativeUserIds",
          dataProviderClass = APIDataProvider.class)
    @Description("Verify GET user API with invalid user IDs")
    public void verifyGetUserWithInvalidIds(
            int userId,
            int expectedStatusCode,
            String expectedName,
            String expectedEmail) {

    	  // Rename parameters in Allure report
    	AllureParameterUtils.showUserIdOnly(
    	        "verifyGetUserWithInvalidIds",
    	        userId,
    	        expectedStatusCode,
    	        expectedName,
    	        expectedEmail
    	);
        // When: Send GET request
        Response response = userAPI.getUser(userId);


        // Then: Validate expected status code
        Allure.step("Validate response for invalid user ID: " + userId, () -> {

            Assert.assertEquals(
                    response.getStatusCode(),
                    expectedStatusCode,
                    "Unexpected status code for invalid user ID: " + userId
            );
        });
    }
}