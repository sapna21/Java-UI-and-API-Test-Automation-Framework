
package com.sdet.apiUtils;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class APIReportListener implements ITestListener {

    @Override
    public void onStart(org.testng.ITestContext context) {
        APIExtentReport.setupReport();
    }


    @Override
    public void onTestStart(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        Object[] parameters = result.getParameters();

        // Display User ID for data-driven tests
        
        if (testName.equals("verifyGetUserWithMultipleIds")
                || testName.equals("verifyGetUserWithInvalidIds")) {

            if (parameters.length > 0) {
                testName += " - User ID: " + parameters[0];
            }
        }

        // Add test description
        String description = result.getMethod().getDescription();

        if (description != null && !description.isEmpty()) {
            testName += " - " + description;
        }

        APIExtentReport.createTest(testName);
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        if (APIExtentReport.getTest() != null) {
        	APIExtentReport.getTest().pass(
        	        "API test passed successfully. Execution completed without assertion failures."
        	);
        }
        APIExtentReport.removeTest();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        if (APIExtentReport.getTest() != null) {
            APIExtentReport.getTest().fail(result.getThrowable());
        }
        APIExtentReport.removeTest();
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        if (APIExtentReport.getTest() != null) {

            Throwable throwable = result.getThrowable();

            String skipMessage = (throwable != null)
                    ? throwable.getMessage()
                    : "No skip reason provided";

            APIExtentReport.getTest().skip(
                    "API test skipped. Reason: " + skipMessage
            );
        }

        APIExtentReport.removeTest();
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        APIExtentReport.flushReport();
    }
}
