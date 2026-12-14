package com.sdet.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.base.BaseTest;
import com.sdet.config.ConfigReader;
import com.sdet.pages.LoginPage;
import com.sdet.testUtils.TestDataProvider;
import com.sdet.testUtils.UIExtentReport;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Allure;
import io.qameta.allure.model.Parameter;

public class LoginTest extends BaseTest {

	@Feature("Login")
	@Story("Verify login with valid and invalid credentials")
	@Severity(SeverityLevel.CRITICAL)
    @Test(
        dataProvider = "loginData",
        dataProviderClass = TestDataProvider.class)
    public void verifyLoginWithMultipleData(
            String username, String password, String scenario) {
		
		Allure.getLifecycle().updateTestCase(testResult ->
	    testResult.getParameters().stream()
	        .filter(parameter -> "arg1".equals(parameter.getName()))
	        .forEach(parameter -> 
	            parameter.setValue("********")
	                     .setMode(Parameter.Mode.MASKED)
	        )
	);

        getDriver().get(ConfigReader.getProperty("url"));
        
        UIExtentReport.logApplicationURL(getDriver().getCurrentUrl());

        UIExtentReport.getTest().info("Test Scenario: " + scenario);
        
        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.login(username, password);

        String message = loginPage.getFlashMessage();
        //System.out.println("Scenario: " + scenario);
       // System.out.println("Username: " + username);
        //System.out.println("Actual message: " + message);
        //System.out.println("Current URL: " + getDriver().getCurrentUrl());

        if (scenario.equalsIgnoreCase("validLogin")) {

            Assert.assertTrue(
                message.contains("You logged into a secure area!"),
                "Valid login failed"
            );

        } else if (scenario.equalsIgnoreCase("invalidLogin")) {

            Assert.assertTrue( 
                message.contains("Your username is invalid!"),
                "Invalid login validation failed"
            );

        }

        System.out.println(
            "Executed scenario: " + scenario
        );
        
		/* Assert.fail("Temporary failure to verify Allure screenshot"); */
    }


   
	/*
	 * @Test public void verifyScreenshotOnFailure() {
	 * 
	 * getDriver().get( ConfigReader.getProperty("url") );
	 * 
	 * Assert.fail("Intentional failure to test screenshot capture"); }
	 */


}