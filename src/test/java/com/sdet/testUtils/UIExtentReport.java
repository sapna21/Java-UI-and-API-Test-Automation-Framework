
package com.sdet.testUtils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class UIExtentReport {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    public static void setupReport() {

        ExtentSparkReporter sparkReporter =
                new ExtentSparkReporter("test-output/UI/ExtentReport.html");

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Framework", "Selenium UI Automation");
        extent.setSystemInfo("Language", "Java");
        extent.setSystemInfo("Test Runner", "TestNG");
    }

    public static void createTest(String testName) {
        ExtentTest test = extent.createTest(testName);
        extentTest.set(test);
    }

    public static ExtentTest getTest() {
        return extentTest.get();
    }
    
    public static void removeTest() {
        extentTest.remove();
    }

    public static void logBrowser(String browserName) {
        if (getTest() != null) {
            getTest().info("Browser: " + browserName);
        }
    }
    
    public static void logApplicationURL(String url) {
        if (getTest() != null) {
            getTest().info("Application URL: " + url);
        }
    }
    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}
