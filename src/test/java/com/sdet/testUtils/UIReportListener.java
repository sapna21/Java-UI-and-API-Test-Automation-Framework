
package com.sdet.testUtils;


import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.sdet.config.ConfigReader;
import com.sdet.driver.DriverManager;
import com.sdet.utilities.ScreenshotUtil;

import io.qameta.allure.Allure;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Properties;
public class UIReportListener implements ITestListener {

    @Override
    public void onStart(org.testng.ITestContext context) {
        UIExtentReport.setupReport();
        createAllureEnvironmentFile();
    }

    private void createAllureEnvironmentFile() {

        Properties environment = new Properties();

        String browser = ConfigReader.getProperty("browser");
        String testEnvironment = ConfigReader.getProperty("environment");
        String headless = System.getProperty("headless", "false");

        environment.setProperty("Framework", "Selenium Java");
        environment.setProperty("Language", "Java");
        environment.setProperty("Test Runner", "TestNG");
        environment.setProperty("Environment", testEnvironment);
        environment.setProperty("Browser", browser);
        environment.setProperty(
            "Execution Mode",
            Boolean.parseBoolean(headless) ? "Headless" : "Headed"
        );

        String resultsDirectory = System.getProperty(
            "allure.results.directory",
            "target/allure-results-ui"
        );

        File directory = new File(resultsDirectory);
        directory.mkdirs();

        try (FileOutputStream output = new FileOutputStream(
                new File(directory, "environment.properties"))) {

            environment.store(output, "Allure Environment Details");

        } catch (IOException e) {
            throw new RuntimeException(
                "Unable to create Allure environment.properties", e
            );
        }
    }
    

	@Override
	public void onTestStart(ITestResult result) {
	
	    String testName = result.getMethod().getMethodName();
	
	    Object[] parameters = result.getParameters();
	
	    // Add the scenario to the Extent test name
	    if (parameters.length >= 3 && parameters[2] instanceof String) {
	        testName += " - " + parameters[2];
	    }
	
	    String description = result.getMethod().getDescription();
	
	    if (description != null && !description.isEmpty()) {
	        testName += " - " + description;
	    }
	
	    UIExtentReport.createTest(testName);
	
	    WebDriver driver = DriverManager.getDriver();
	
	    if (driver != null) {
	        UIExtentReport.logBrowser(
	            ConfigReader.getProperty("browser")
	        );
	    }
	}

    @Override
    public void onTestSuccess(ITestResult result) {

        long duration = result.getEndMillis() - result.getStartMillis();

        UIExtentReport.getTest().pass(
                "Test passed successfully"
                + "<br>Execution Time: " + duration + " ms"
        );
        
        UIExtentReport.removeTest();
    }

    @Override
    public void onTestFailure(ITestResult result) {

        UIExtentReport.getTest().fail(result.getThrowable());

        WebDriver driver = DriverManager.getDriver();

        if (driver != null) {

            String screenshotPath = ScreenshotUtil.captureScreenshot(
                    driver,
                    result.getMethod().getMethodName()
            );
            
            //allure report
            try (InputStream screenshot =
                    Files.newInputStream(Paths.get(screenshotPath))) {

                Allure.addAttachment(
                        "Failure Screenshot",
                        "image/png",
                        screenshot,
                        ".png"
                );

            } catch (IOException e) {
                e.printStackTrace();
            }
            
            
			/*
			 * System.out.println("Screenshot path: " + screenshotPath);
			 * System.out.println("Screenshot absolute path: " + new
			 * java.io.File(screenshotPath).getAbsolutePath());
			 */
            //extent report
            UIExtentReport.getTest().fail(
                    "Failure Screenshot",
                    MediaEntityBuilder.createScreenCaptureFromPath(
                    		new java.io.File(screenshotPath).getAbsolutePath()
                    ).build()
            );
        }
        UIExtentReport.removeTest();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        UIExtentReport.getTest().skip("Test skipped");
        UIExtentReport.removeTest();
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        UIExtentReport.flushReport();
    }
}
