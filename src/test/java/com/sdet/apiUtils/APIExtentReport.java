
package com.sdet.apiUtils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class APIExtentReport {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
    
    // Prevent object creation
    private APIExtentReport() {
    }

    public static synchronized  void setupReport() {
    	  if (extent != null) {
    	        return;
    	    }

        ExtentSparkReporter sparkReporter =
                new ExtentSparkReporter("test-output/API/APIExtentReport.html");

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Framework", "REST Assured API Automation");
        extent.setSystemInfo("Language", "Java");
        extent.setSystemInfo("Test Runner", "TestNG");
    }

    public static void createTest(String testName) {
    	 if (extent != null) {
	        ExtentTest test = extent.createTest(testName);
	        extentTest.set(test);
    	 }
    }

    public static ExtentTest getTest() {
        return extentTest.get();
    }
    
    public static void removeTest() {
        extentTest.remove();
    }
    
    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}
