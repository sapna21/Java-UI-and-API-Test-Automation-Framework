package com.sdet.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.sdet.config.ConfigReader;
import com.sdet.driver.DriverFactory;
import com.sdet.driver.DriverManager;
import com.sdet.testUtils.UIExtentReport;

public class BaseTest {
	
	   protected WebDriver driver;

	    @BeforeMethod
	    public void setUp() {

	    	String browser =
	                ConfigReader.getProperty("browser");
	        
	    	WebDriver driver =
	                DriverFactory.createDriver(browser);

	        DriverManager.setDriver(driver); //Stores the browser for the current thread
	       
	        UIExtentReport.logBrowser(browser);
	    
	    }
	    

	    protected WebDriver getDriver() {  //Retrieves the current thread's browser
	        return DriverManager.getDriver();
	    }

	    @AfterMethod
	    public void tearDown() {  //Closes the browser and cleans up

	    	 WebDriver driver = DriverManager.getDriver();

	         if (driver != null) {
	             driver.quit();
	         }

	         DriverManager.unload();  //Removes the thread's driver reference
	    }

}
