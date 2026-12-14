package com.sdet.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class APIConfig {
	
	
	private static Properties properties = new Properties();
	
	static {
		try {
			 FileInputStream file = new FileInputStream(
	                    "src/test/resources/api.properties");

	            properties.load(file);
	            file.close();
		} catch(IOException e) {
			throw new RuntimeException("Failed to load API properties", e);
			
		}
	}
	

	

    public static String getBaseURI() {
    	
    	
    	 String environment = System.getProperty("environment");
    	 

    	    if (environment == null || environment.isBlank()) {
    	        environment = properties.getProperty("environment");
    	    }
			
    	    if (environment == null || environment.isBlank()) {
                throw new IllegalStateException(
                        "Environment is not configured in api.properties");
            }

            String baseURI = properties.getProperty(
                    environment + ".baseURI");

            if (baseURI == null || baseURI.isBlank()) {
                throw new IllegalStateException(
                        "Base URI is not configured for environment: " + environment);
            }

            /*
			 * System.out.println("Environment: " + environment);
			 * System.out.println("Base URI: " + properties.getProperty(environment +
			 * ".baseURI"));
			 */
            return baseURI;
        }
    
    public static long getResponseTimeThreshold() {
        return Long.parseLong(
            properties.getProperty("response.time.threshold", "2000")
        );
    }
    
   // Reads response.time.threshold from api.properties.
	//Converts the value from String into a long.
	//Uses 2000 ms as a fallback if the property is missing.
	
    
}
