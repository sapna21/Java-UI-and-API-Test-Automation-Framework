package com.sdet.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.config.ConfigReader;

public class ConfigTest {
	
	@Test
    public void verifyConfigValues() {

        String browser = ConfigReader.getProperty("browser");
        String url = ConfigReader.getProperty("url");
        String timeout = ConfigReader.getProperty("timeout");

        System.out.println("Browser: " + browser);
        System.out.println("URL: " + url);
        System.out.println("Timeout: " + timeout);

        Assert.assertEquals(browser, "chrome");
        Assert.assertNotNull(url);
        Assert.assertEquals(timeout, "10");
    }

}
